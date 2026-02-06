package processing;

import common.Property;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;

class AverageResidentialTotalLivableAreaProcessorTest {
    
    @Test
    void testNull() {
        List<Property> properties = new ArrayList<>();
        properties.add(new Property(100000.0, 1000.0, "19104"));
        AverageResidentialTotalLivableAreaProcessor processor = new AverageResidentialTotalLivableAreaProcessor(properties);
        int result = processor.getAverageTotalLivableArea(null);

        System.out.println("testNull: " + result);
        assertEquals(0, result);
    }
    
    @Test
    void testEmpty() {
        List<Property> properties = new ArrayList<>();
        properties.add(new Property(100000.0, 1000.0, "19104"));
        AverageResidentialTotalLivableAreaProcessor processor = new AverageResidentialTotalLivableAreaProcessor(properties);
        int result = processor.getAverageTotalLivableArea("");

        System.out.println("testEmpty: " + result);
        assertEquals(0, result);
    }

    @Test
    void testValid() {
        List<Property> properties = new ArrayList<>();
        properties.add(new Property(100000.0, 1000.0, "19104"));
        properties.add(new Property(200000.0, 2000.0, "19104"));
        properties.add(new Property(150000.0, 1500.0, "19104"));
        AverageResidentialTotalLivableAreaProcessor processor = new AverageResidentialTotalLivableAreaProcessor(properties);
        int result = processor.getAverageTotalLivableArea("19104");

        System.out.println("testValid: " + result);
        assertEquals(1500, result);
    }
    
    @Test
    void testNoMatch() {
        List<Property> properties = new ArrayList<>();
        properties.add(new Property(100000.0, 1000.0, "19104"));
        AverageResidentialTotalLivableAreaProcessor processor = new AverageResidentialTotalLivableAreaProcessor(properties);
        int result = processor.getAverageTotalLivableArea("99999");

        System.out.println("testNoMatch: " + result);
        assertEquals(0, result);
    }
    
    @Test
    void testNullValue() {
        List<Property> properties = new ArrayList<>();
        properties.add(new Property(100000.0, 1000.0, "19104"));
        properties.add(new Property(200000.0, null, "19104"));
        properties.add(new Property(150000.0, 1500.0, "19104"));
        AverageResidentialTotalLivableAreaProcessor processor = new AverageResidentialTotalLivableAreaProcessor(properties);
        int result = processor.getAverageTotalLivableArea("19104");

        System.out.println("testNullValue: " + result);
        assertEquals(1250, result);
    }
    
    @Test
    void testRounding() {
        List<Property> properties = new ArrayList<>();
        properties.add(new Property(100000.0, 1000.0, "19104"));
        properties.add(new Property(200000.0, 2000.0, "19104"));
        properties.add(new Property(150000.0, 1501.0, "19104"));
        AverageResidentialTotalLivableAreaProcessor processor = new AverageResidentialTotalLivableAreaProcessor(properties);
        int result = processor.getAverageTotalLivableArea("19104");
        System.out.println("testRounding: " + result);
        assertEquals(1500, result);
    }
    
    @Test
    void testDifferentZips() {
        List<Property> properties = new ArrayList<>();
        properties.add(new Property(100000.0, 1000.0, "19104"));
        properties.add(new Property(200000.0, 2000.0, "19103"));
        properties.add(new Property(150000.0, 1500.0, "19104"));
        AverageResidentialTotalLivableAreaProcessor processor = new AverageResidentialTotalLivableAreaProcessor(properties);
        int result = processor.getAverageTotalLivableArea("19104");

        System.out.println("testDifferentZips: " + result);
        assertEquals(1250, result);
    }
    
    @Test
    void testEmptyList() {
        List<Property> properties = new ArrayList<>();
        AverageResidentialTotalLivableAreaProcessor processor = new AverageResidentialTotalLivableAreaProcessor(properties);
        int result = processor.getAverageTotalLivableArea("19104");

        System.out.println("testEmptyList: " + result);
        assertEquals(0, result);
    }
    
    @Test
    void testAllInvalid() {
        List<Property> properties = new ArrayList<>();
        properties.add(new Property(100000.0, null, "19104"));
        properties.add(new Property(200000.0, 0.0, "19104"));
        properties.add(new Property(150000.0, -1000.0, "19104"));
        AverageResidentialTotalLivableAreaProcessor processor = new AverageResidentialTotalLivableAreaProcessor(properties);
        int result = processor.getAverageTotalLivableArea("19104");

        System.out.println("testAllInvalid: " + result);
        assertEquals(0, result);
    }
}
