package processing;

import common.Property;
import common.PopulationInsert;
import java.util.List;
import java.util.Map;

public interface PropertyProcessorStrategy {
    int calculate(String zip, List<Property> properties, Map<String, PopulationInsert> populationMap);
}
