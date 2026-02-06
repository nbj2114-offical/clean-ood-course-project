package processing;

import common.Property;
import common.PopulationInsert;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class ResidentialMarketValuePerCapitaProcessorTest {
    
    @Test
    void testNull() {
        List<Property> properties = new ArrayList<>();
        properties.add(new Property(100000.0, 1000.0, "19104"));
        Map<String, PopulationInsert> popMap = new HashMap<>();
        popMap.put("19104", new PopulationInsert("19104", 1000));
        ResidentialMarketValuePerCapitaProcessor processor = new ResidentialMarketValuePerCapitaProcessor(properties, popMap);
        int result = processor.getMarketValuePerCapita(null);

        System.out.println("testNull: " + result);
        assertEquals(0, result);
    }
    
    @Test
    void testInvalidZipLength() {
        List<Property> properties = new ArrayList<>();
        properties.add(new Property(100000.0, 1000.0, "19104"));
        Map<String, PopulationInsert> popMap = new HashMap<>();
        popMap.put("19104", new PopulationInsert("19104", 1000));
        ResidentialMarketValuePerCapitaProcessor processor = new ResidentialMarketValuePerCapitaProcessor(properties, popMap);
        int result = processor.getMarketValuePerCapita("333");

        System.out.println("testInvalidZipLength: " + result);
        assertEquals(0, result);
    }

    @Test
    void testValid() {
        List<Property> properties = new ArrayList<>();
        properties.add(new Property(100000.0, 1000.0, "19104"));
        properties.add(new Property(200000.0, 2000.0, "19104"));
        properties.add(new Property(150000.0, 1500.0, "19104"));
        Map<String, PopulationInsert> popMap = new HashMap<>();
        popMap.put("19104", new PopulationInsert("19104", 1000));
        ResidentialMarketValuePerCapitaProcessor processor = new ResidentialMarketValuePerCapitaProcessor(properties, popMap);
        int result = processor.getMarketValuePerCapita("19104");

        System.out.println("testValid: " + result);
        assertEquals(450, result);
    }
    
    @Test
    void testZipNotInPopulationMap() {
        List<Property> properties = new ArrayList<>();
        properties.add(new Property(100000.0, 1000.0, "19104"));
        Map<String, PopulationInsert> popMap = new HashMap<>();
        ResidentialMarketValuePerCapitaProcessor processor = new ResidentialMarketValuePerCapitaProcessor(properties, popMap);
        int result = processor.getMarketValuePerCapita("19104");

        System.out.println("testZipNotInPopulationMap: " + result);
        assertEquals(0, result);
    }
    
    @Test
    void testZeroPopulation() {
        List<Property> properties = new ArrayList<>();
        properties.add(new Property(100000.0, 1000.0, "19104"));
        Map<String, PopulationInsert> popMap = new HashMap<>();
        popMap.put("19104", new PopulationInsert("19104", 0));
        ResidentialMarketValuePerCapitaProcessor processor = new ResidentialMarketValuePerCapitaProcessor(properties, popMap);
        int result = processor.getMarketValuePerCapita("19104");

        System.out.println("testZeroPopulation: " + result);
        assertEquals(0, result);
    }
    
    @Test
    void testNullMarketValue() {
        List<Property> properties = new ArrayList<>();
        properties.add(new Property(100000.0, 1000.0, "19104"));
        properties.add(new Property(null, 2000.0, "19104"));
        properties.add(new Property(150000.0, 1500.0, "19104"));
        Map<String, PopulationInsert> popMap = new HashMap<>();
        popMap.put("19104", new PopulationInsert("19104", 1000));
        ResidentialMarketValuePerCapitaProcessor processor = new ResidentialMarketValuePerCapitaProcessor(properties, popMap);
        int result = processor.getMarketValuePerCapita("19104");

        System.out.println("testNullMarketValue: " + result);
        assertEquals(250, result);
    }
    
    @Test
    void testNoMatch() {
        List<Property> properties = new ArrayList<>();
        properties.add(new Property(100000.0, 1000.0, "19104"));
        Map<String, PopulationInsert> popMap = new HashMap<>();
        popMap.put("19104", new PopulationInsert("19104", 1000));
        ResidentialMarketValuePerCapitaProcessor processor = new ResidentialMarketValuePerCapitaProcessor(properties, popMap);
        int result = processor.getMarketValuePerCapita("99999");

        System.out.println("testNoMatch: " + result);
        assertEquals(0, result);
    }
    
    @Test
    void testRounding() {
        List<Property> properties = new ArrayList<>();
        properties.add(new Property(100000.0, 1000.0, "19104"));
        properties.add(new Property(200000.0, 2000.0, "19104"));
        Map<String, PopulationInsert> popMap = new HashMap<>();
        popMap.put("19104", new PopulationInsert("19104", 3));
        ResidentialMarketValuePerCapitaProcessor processor = new ResidentialMarketValuePerCapitaProcessor(properties, popMap);
        int result = processor.getMarketValuePerCapita("19104");
        System.out.println("testRounding: " + result);
        assertEquals(100000, result);
    }
    
    @Test
    void testDifferentZips() {
        List<Property> properties = new ArrayList<>();
        properties.add(new Property(100000.0, 1000.0, "19104"));
        properties.add(new Property(200000.0, 2000.0, "19103"));
        properties.add(new Property(150000.0, 1500.0, "19104"));
        Map<String, PopulationInsert> popMap = new HashMap<>();
        popMap.put("19104", new PopulationInsert("19104", 1000));
        ResidentialMarketValuePerCapitaProcessor processor = new ResidentialMarketValuePerCapitaProcessor(properties, popMap);
        int result = processor.getMarketValuePerCapita("19104");

        System.out.println("testDifferentZips: " + result);
        assertEquals(250, result);
    }
    
    @Test
    void testEmptyList() {
        List<Property> properties = new ArrayList<>();
        Map<String, PopulationInsert> popMap = new HashMap<>();
        popMap.put("19104", new PopulationInsert("19104", 1000));
        ResidentialMarketValuePerCapitaProcessor processor = new ResidentialMarketValuePerCapitaProcessor(properties, popMap);
        int result = processor.getMarketValuePerCapita("19104");

        System.out.println("testEmptyList: " + result);
        assertEquals(0, result);
    }
    
    @Test
    void testAllInvalid() {
        List<Property> properties = new ArrayList<>();
        properties.add(new Property(null, 1000.0, "19104"));
        properties.add(new Property(0.0, 2000.0, "19104"));
        properties.add(new Property(-1000.0, 1500.0, "19104"));
        Map<String, PopulationInsert> popMap = new HashMap<>();
        popMap.put("19104", new PopulationInsert("19104", 1000));
        ResidentialMarketValuePerCapitaProcessor processor = new ResidentialMarketValuePerCapitaProcessor(properties, popMap);
        int result = processor.getMarketValuePerCapita("19104");

        System.out.println("testAllInvalid: " + result);
        assertEquals(0, result);
    }
}
