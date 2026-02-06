package processing;

import common.Property;
import common.PopulationInsert;
import org.junit.jupiter.api.Test;
import java.util.*;


import static org.junit.jupiter.api.Assertions.assertEquals;


public class TotalLivableAreaPerCapitaTest{
    @Test
    public void testLivableAreaPerCapita() {
        List<Property> property = new ArrayList<>();
        property.add(new Property(0.0, 500.0,"10027"));
        property.add(new Property(0.0, 700.0,"10027"));
        property.add(new Property(0.0, 800.0,"10027"));

        Map<String,PopulationInsert> pop = new HashMap<>();
        pop.put("10027", new PopulationInsert("10027",500));
        TotalLivableAreaProcessor processor = new TotalLivableAreaProcessor(property, pop);

        int result = processor.getLivableAreaPerCapita("10027");
        assertEquals(4, result);
    }
    @Test
    public void testZipNotInPop() {
        List<Property> property = new ArrayList<>();
        property.add(new Property(0.0, 300.0, "10027"));
        Map<String, PopulationInsert> pop = new HashMap<>();
        TotalLivableAreaProcessor processor = new TotalLivableAreaProcessor(property, pop);

        int result = processor.getLivableAreaPerCapita("10027");
        assertEquals(0, result);
    }
    @Test
    public void testNotZipLength() {
        List<Property> property = new ArrayList<>();
        Map<String, PopulationInsert> pop = new HashMap<>();
        TotalLivableAreaProcessor processor = new TotalLivableAreaProcessor(property, pop);

        int result = processor.getLivableAreaPerCapita("333");
        assertEquals(0, result);
    }
    @Test
    public void testZeroPop() {
        List<Property> property = new ArrayList<>();
        property.add(new Property(0.0, 300.0, "10027"));
        Map<String, PopulationInsert> pop = new HashMap<>();
        pop.put("10027", new PopulationInsert("10027", 0));
        TotalLivableAreaProcessor processor = new TotalLivableAreaProcessor(property, pop);

        int result = processor.getLivableAreaPerCapita("10027");
        assertEquals(0, result);
    }
    @Test
    public void testNoPropInZip() {
        List<Property> property = new ArrayList<>();
        property.add(new Property(0.0, 300.0, "10027"));
        Map<String, PopulationInsert> pop = new HashMap<>();
        pop.put("10028", new PopulationInsert("10028", 20));

        TotalLivableAreaProcessor processor = new TotalLivableAreaProcessor(property, pop);

        int result = processor.getLivableAreaPerCapita("10028");
        assertEquals(0, result);
    }
    @Test
    public void testPropWithNullTotalArea() {
        List<Property> property = new ArrayList<>();
        property.add(new Property(0.0, null, "10027"));
        property.add(new Property(0.0, 400.0, "10027"));
        Map<String, PopulationInsert> pop = new HashMap<>();
        pop.put("10027", new PopulationInsert("10027", 20));
        TotalLivableAreaProcessor processor = new TotalLivableAreaProcessor(property, pop);

        int result = processor.getLivableAreaPerCapita("10027");
        assertEquals(20, result);
    }
    @Test
    public void testNullZip() {
        List<Property> property = new ArrayList<>();
        Map<String, PopulationInsert> pop = new HashMap<>();
        TotalLivableAreaProcessor processor = new TotalLivableAreaProcessor(property, pop);

        int result = processor.getLivableAreaPerCapita(null);
        assertEquals(0, result);
    }
    @Test
    public void testPropWithZeroOrNegativeArea() {
        List<Property> property = new ArrayList<>();
        property.add(new Property(0.0, 0.0, "10027"));
        property.add(new Property(0.0, -100.0, "10027"));
        property.add(new Property(0.0, 400.0, "10027"));
        Map<String, PopulationInsert> pop = new HashMap<>();
        pop.put("10027", new PopulationInsert("10027", 20));
        TotalLivableAreaProcessor processor = new TotalLivableAreaProcessor(property, pop);

        int result = processor.getLivableAreaPerCapita("10027");
        assertEquals(20, result);
    }




}

