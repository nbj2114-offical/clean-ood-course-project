package processing;

import common.Property;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;

class AverageResidentialMarketValueProcessorTest {
    
    @Test
    void testNull() {
        List<Property> properties = new ArrayList<>();
        properties.add(new Property(100000.0, 1000.0, "19104"));
        AverageResidentialMarketValueProcessor processor = new AverageResidentialMarketValueProcessor(properties);
        int result = processor.getAverageMarketValue(null);

        System.out.println("testNull: " + result);
        assertEquals(0, result);
    }
    @Test
    void testEmpty() {
        List<Property> properties = new ArrayList<>();
        properties.add(new Property(100000.0, 1000.0, "19104"));
        AverageResidentialMarketValueProcessor processor = new AverageResidentialMarketValueProcessor(properties);
        int result = processor.getAverageMarketValue("");

        System.out.println("testEmpty: " + result);
        assertEquals(0, result);
    }

    @Test
    void testValid() {
        List<Property> properties = new ArrayList<>();
        properties.add(new Property(100000.0, 1000.0, "19104"));
        properties.add(new Property(200000.0, 2000.0, "19104"));
        properties.add(new Property(150000.0, 1500.0, "19104"));
        AverageResidentialMarketValueProcessor processor = new AverageResidentialMarketValueProcessor(properties);
        int result = processor.getAverageMarketValue("19104");

        System.out.println("testValid: " + result);
        assertEquals(150000, result);
    }
    @Test
    void testNoMatch() {
        List<Property> properties = new ArrayList<>();
        properties.add(new Property(100000.0, 1000.0, "19104"));
        AverageResidentialMarketValueProcessor processor = new AverageResidentialMarketValueProcessor(properties);
        int result = processor.getAverageMarketValue("99999");

        System.out.println("testNoMatch: " + result);
        assertEquals(0, result);
    }
    
    @Test
    void testNullValue() {
        List<Property> properties = new ArrayList<>();
        properties.add(new Property(100000.0, 1000.0, "19104"));
        properties.add(new Property(null, 2000.0, "19104"));
        properties.add(new Property(150000.0, 1500.0, "19104"));
        AverageResidentialMarketValueProcessor processor = new AverageResidentialMarketValueProcessor(properties);
        int result = processor.getAverageMarketValue("19104");

        System.out.println("testNullValue: " + result);
        assertEquals(125000, result);
    }
    
    @Test
    void testZeroValue() {
        List<Property> properties = new ArrayList<>();
        properties.add(new Property(100000.0, 1000.0, "19104"));
        properties.add(new Property(0.0, 2000.0, "19104"));
        properties.add(new Property(150000.0, 1500.0, "19104"));
        AverageResidentialMarketValueProcessor processor = new AverageResidentialMarketValueProcessor(properties);
        int result = processor.getAverageMarketValue("19104");
        System.out.println("testZeroValue: " + result);
        assertEquals(125000, result);
    }
    @Test
    void testNegativeValue() {
        List<Property> properties = new ArrayList<>();
        properties.add(new Property(100000.0, 1000.0, "19104"));
        properties.add(new Property(-5000.0, 2000.0, "19104"));
        properties.add(new Property(150000.0, 1500.0, "19104"));
        AverageResidentialMarketValueProcessor processor = new AverageResidentialMarketValueProcessor(properties);
        int result = processor.getAverageMarketValue("19104");

        System.out.println("testNegativeValue: " + result);
        assertEquals(125000, result);
    }
    
    @Test
    void testRounding() {
        List<Property> properties = new ArrayList<>();
        properties.add(new Property(100000.0, 1000.0, "19104"));
        properties.add(new Property(200000.0, 2000.0, "19104"));
        properties.add(new Property(150001.0, 1500.0, "19104"));
        AverageResidentialMarketValueProcessor processor = new AverageResidentialMarketValueProcessor(properties);
        int result = processor.getAverageMarketValue("19104");
        System.out.println("testRounding: " + result);
        assertEquals(150000, result);
    }
    
    @Test
    void testDifferentZips() {
        List<Property> properties = new ArrayList<>();
        properties.add(new Property(100000.0, 1000.0, "19104"));
        properties.add(new Property(200000.0, 2000.0, "19103"));
        properties.add(new Property(150000.0, 1500.0, "19104"));
        AverageResidentialMarketValueProcessor processor = new AverageResidentialMarketValueProcessor(properties);
        int result = processor.getAverageMarketValue("19104");

        System.out.println("testDifferentZips: " + result);
        assertEquals(125000, result);
    }
    
    @Test
    void testEmptyList() {
        List<Property> properties = new ArrayList<>();
        AverageResidentialMarketValueProcessor processor = new AverageResidentialMarketValueProcessor(properties);
        int result = processor.getAverageMarketValue("19104");

        System.out.println("testEmptyList: " + result);
        assertEquals(0, result);
    }
    
    @Test
    void testAllInvalid() {
        List<Property> properties = new ArrayList<>();
        properties.add(new Property(null, 1000.0, "19104"));
        properties.add(new Property(0.0, 2000.0, "19104"));
        properties.add(new Property(-1000.0, 1500.0, "19104"));
        AverageResidentialMarketValueProcessor processor = new AverageResidentialMarketValueProcessor(properties);
        int result = processor.getAverageMarketValue("19104");

        System.out.println("testAllInvalid: " + result);
        assertEquals(0, result);
    }
}


