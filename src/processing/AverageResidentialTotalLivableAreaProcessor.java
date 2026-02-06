package processing;

import common.Property;
import common.PopulationInsert;
import java.util.List;
import java.util.Map;

public class AverageResidentialTotalLivableAreaProcessor implements PropertyProcessorStrategy {
    private List<Property> properties;
    
    
    
    @Override
    public int calculate(String zip, List<Property> properties, Map<String, PopulationInsert> populationMap) {
        if (zip == null || !zip.matches("\\d{5}")) { //consistent across all strategy implementations
            return 0;
        }
        if (properties == null) {
            return 0;
        }
        
        double total = 0.0;
        int count = 0;
        
        for (Property p : properties) {
            if (p == null) continue;
            if (zip.equals(p.getZipCode())) {
                Double totalLivableArea = p.getTotalLivableArea();
                
                if (totalLivableArea != null && totalLivableArea > 0) {
                    total += totalLivableArea;
                    count++;
                }
            }
        }
        
        if (count == 0) {
            return 0;
        }
        
        double average = total / count;
        return (int) Math.round(average);
    }
}
