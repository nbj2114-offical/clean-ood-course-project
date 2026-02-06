package processing;

import common.Property;
import common.PopulationInsert;
import java.util.List;
import java.util.Map;

public class AverageResidentialMarketValueProcessor implements PropertyProcessorStrategy {
/*Removed private List<Property> properties instance because we now have Project Processor
which takes the data from the data management tier and passes it in

Also removed a constructor that accepted List<Property> because we don't need
to load or hold data here at all, just focus on the strategy pattern implementation
*/


    @Override
    public int calculate(String zip, List<Property> properties, Map<String, PopulationInsert> populationMap) {
        if (zip == null || !zip.matches("\\d{5}")) { //copied from ParkingViolationSummaryByZip, zipcode must be 5 digits (takes care of if zip.isEmpty())
            return 0;
        }
        if (properties == null) {
            return 0;
        } //also need to check that properties isn't null since we take that as an argument in our method


        double total = 0.0;
        int count = 0;

        for (Property p : properties) {
            if (p == null) {
                continue; //adding more defensive programming checks
            }
            if (zip.equals(p.getZipCode())) {
                Double marketValue = p.getMarketValue();

                if (marketValue != null && marketValue > 0) {
                    total += marketValue;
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
/*removed getAverageMarketValue(zip) because the strategy pattern no longer owns
data and can be accessed from the PropertyProcessorStrategy interface
*/
