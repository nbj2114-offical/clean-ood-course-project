//Will create objects from each Processing tier file, which the UI will directly interact with 
package processing;

import common.ParkingViolation;
import common.PopulationInsert;
import common.Property;
import datamanagement.CSVViolationReader;
import datamanagement.JSONViolationReader;
import datamanagement.PopulationData;
import datamanagement.PropertyReader;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Map;

public class ProjectProcessor {

    // Data-management tier objects
    private final PropertyReader propertyReader;
    private final PopulationData populationData;
    private final CSVViolationReader csvViolationReader;
    private final JSONViolationReader jsonViolationReader;

    // Loaded data
    private List<Property> properties;
    private Map<String, PopulationInsert> populationByZip;

    // Processor-tier objects (menu options)
    private TotalPopZipCodesProcessor totalPopProcessor;

    // Strategy pattern added: property-based menu options (3, 4, 5) all use the PropertyProcessorStrategy interface
    private PropertyProcessorStrategy avgMarketValueStrategy; // option 3
    private PropertyProcessorStrategy avgLivableAreaStrategy; // option 4
    private PropertyProcessorStrategy marketValuePerCapitaStrategy; // option 5

    private TotalLivableAreaProcessor totalLivableAreaPerCapitaProcessor; // option 6
    private ParkingFinePerZipCode finesPerZipProcessor; // option 2
    private ParkingViolationSummaryByZip violationSummaryProcessor; // option 7

    public ProjectProcessor(PropertyReader propertyReader,
                            PopulationData populationData,
                            CSVViolationReader csvViolationReader,
                            JSONViolationReader jsonViolationReader) {

        this.propertyReader = propertyReader;
        this.populationData = populationData;
        this.csvViolationReader = csvViolationReader;
        this.jsonViolationReader = jsonViolationReader;
    }

    // Loading data + setting up processors:
    public void load(String format, String parkingFile, String propertyFile, String populationFile) {
        if (format == null || parkingFile == null || propertyFile == null || populationFile == null) {
            throw new IllegalArgumentException("Runtime arguments cannot be null."); // ensures none of our runtime arguments are null
        }

        String fmt = format.trim().toLowerCase();
        if (!fmt.equals("csv") && !fmt.equals("json")) {
            throw new IllegalArgumentException("Parking file format must be 'csv' or 'json'."); //ensures everything is either csv or json for defensive programming
        }

        // Basic file checks (avoid stack traces in UI)
        requireReadableFile(propertyFile, "Property values file cannot be opened.");
        requireReadableFile(populationFile, "Population file cannot be opened.");
        requireReadableFile(parkingFile, "Parking violations file cannot be opened.");

        // Read properties
        try {
            this.properties = propertyReader.readProperties(propertyFile);
        } catch (IOException e) {
            throw new IllegalStateException("Error reading property file.");
        }

        // Read population
        this.populationByZip = populationData.readPopulationData(populationFile);

        // Build processors that depend on properties/population
        this.totalPopProcessor = new TotalPopZipCodesProcessor(populationByZip);
        this.totalLivableAreaPerCapitaProcessor = new TotalLivableAreaProcessor(properties, populationByZip);

        // Strategy pattern added: initialize the concrete strategy implementations for menu options 3, 4, and 5
        this.avgMarketValueStrategy = new AverageResidentialMarketValueProcessor(); // option 3 strategy
        this.avgLivableAreaStrategy = new AverageResidentialTotalLivableAreaProcessor(); // option 4 strategy
        this.marketValuePerCapitaStrategy = new ResidentialMarketValuePerCapitaProcessor(); // option 5 strategy

        // Read parking violations and load into the menu option 2 + menu option 7 processors
        this.finesPerZipProcessor = new ParkingFinePerZipCode();
        this.violationSummaryProcessor = new ParkingViolationSummaryByZip();

        List<ParkingViolation> violations;
        if (fmt.equals("csv")) {
            violations = csvViolationReader.readCSV(parkingFile);
        } else {
            violations = jsonViolationReader.readJSON(parkingFile);
        }

        for (ParkingViolation v : violations) {
            finesPerZipProcessor.addViolation(v);
            violationSummaryProcessor.addViolation(v);
        }
    }

    private void requireReadableFile(String path, String messageIfBad) {
        File f = new File(path);
        if (!f.exists() || !f.canRead()) {
            throw new IllegalStateException(messageIfBad);
        }
    }

    //Menu option methods that the UI will call so that it does not touch data tier:

    // Menu option 1
    public int getTotalPopulationAllZips() {
        ensureLoaded(totalPopProcessor);
        return totalPopProcessor.getTotalPopulation();
    }

    // Menu option 2
    public Map<String, Double> getFinesPerCapitaByZip() {
        ensureLoaded(finesPerZipProcessor);
        ensureLoaded(populationByZip);
        return finesPerZipProcessor.calculateFinesPerCapita(populationByZip);
    }

    // Menu option 3 (Strategy pattern)
    public int getAverageMarketValue(String zip) {
        ensureLoaded(avgMarketValueStrategy);
        ensureLoaded(properties);
        return avgMarketValueStrategy.calculate(zip, properties, populationByZip);
    }

    // Menu option 4 (Strategy pattern)
    public int getAverageTotalLivableArea(String zip) {
        ensureLoaded(avgLivableAreaStrategy);
        ensureLoaded(properties);
        return avgLivableAreaStrategy.calculate(zip, properties, populationByZip);
    }

    // Menu option 5 (Strategy pattern)
    public int getResidentialMarketValuePerCapita(String zip) {
        ensureLoaded(marketValuePerCapitaStrategy);
        ensureLoaded(properties);
        ensureLoaded(populationByZip);
        return marketValuePerCapitaStrategy.calculate(zip, properties, populationByZip);
    }

    // Menu option 6
    public int getTotalLivableAreaPerCapita(String zip) {
        ensureLoaded(totalLivableAreaPerCapitaProcessor);
        return totalLivableAreaPerCapitaProcessor.getLivableAreaPerCapita(zip);
    }

    // Option 7
    public ParkingViolationSummaryByZip.ViolationSummary getViolationSummaryForZip(String zip) {
        ensureLoaded(violationSummaryProcessor);
        return violationSummaryProcessor.summarizeForZip(zip);
    }

    private void ensureLoaded(Object o) {
        if (o == null) {
            throw new IllegalStateException("Data not loaded. Call load(...) first."); //
        }
        /*
The ensureLoaded method makes sure that all required data and processor objects
have been initialized (this.x = ...) before executing any menu option to help
make sure we have no instances of null exception errors.
        */
    }
}
