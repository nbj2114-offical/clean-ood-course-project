package processing;

import common.PopulationInsert;
import common.Property;

import java.util.List;
import java.util.Map;
public class TotalLivableAreaProcessor {
    private List<Property> properties;
    private Map<String, PopulationInsert> populationInsertMap;

    public TotalLivableAreaProcessor(List<Property> properties, Map<String, PopulationInsert> populationInsertMap) {
        this.properties = properties;
        this.populationInsertMap = populationInsertMap;

    }

    public int getLivableAreaPerCapita(String zip) {
        if (zip == null || zip.length() != 5) {
            return 0;
        }

        PopulationInsert p = populationInsertMap.get(zip);
        if (p == null || p.getPopulation() <= 0) {
            return 0;
        }
        int population = p.getPopulation();

        double totalArea = properties.stream()
                .filter(property -> zip.equals(property.getZipCode()))
                .map(property -> property.getTotalLivableArea())
                .filter(area -> area != null)
                .filter(area -> area > 0)
                .reduce(0.0, (result, val) -> result + val);

        if (totalArea <= 0) {
            return 0;
        }
        double totalLivableAreaPerCapita = totalArea / population;

        int round = (int) Math.round(totalLivableAreaPerCapita);
        return round;
    }
}
