package processing;

import common.PopulationInsert;
import common.Property;
import java.util.List;
import java.util.Map;

public class ResidentialMarketValuePerCapitaProcessor implements PropertyProcessorStrategy {
    // removed the instances for storing data, ProjectProcessor will pass data into the calculate() method

    // also removed the constructor that accepts data, as the strategy pattern doesn't have to own data now either

    
    @Override
    public int calculate(String zip, List<Property> properties, Map<String, PopulationInsert> populationMap) {
        if (zip == null || !zip.matches("\\d{5}")) { //make code consistent across all strategy pattern implementations
            return 0;
        }
        if (properties == null || populationMap == null) {
            return 0;
        } // need to ensure the calculate() arguments  are not null (defensive programming)

        PopulationInsert p = populationMap.get(zip);
        if (p == null || p.getPopulation() <= 0) {
            return 0;
        }
        int population = p.getPopulation();

        double totalMarketValue = 0.0;
        for (Property property : properties) {
            if (property == null) continue;
            
            if (zip.equals(property.getZipCode())) {
                Double marketValue = property.getMarketValue();

                if (marketValue != null && marketValue > 0) {
                    totalMarketValue += marketValue;
                }
            }
        }
        if (totalMarketValue <= 0) {
            return 0;
        }
        double marketValuePerCapita = totalMarketValue / population;
        int round = (int) Math.round(marketValuePerCapita);
        return round;
    }
}

//removed getMarketValuePerCapita(zip) because the caller is now using the strategy interface calculate() method
