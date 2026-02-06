package processing;

import common.PopulationInsert;
import org.junit.jupiter.api.Test;
import java.util.Map;
import java.util.HashMap;


import static org.junit.jupiter.api.Assertions.*;


public class TotalPopZipCodesProcessorTest {


    @Test
    public void testTotalPopOfZip(){
        Map<String, PopulationInsert> testMap = new HashMap<>();
        testMap.put("10027", new PopulationInsert("10027", 1000));
        testMap.put("10028", new PopulationInsert("10028", 2000));
        testMap.put("10029", new PopulationInsert("10029", 3000));


        TotalPopZipCodesProcessor processor = new TotalPopZipCodesProcessor(testMap);


        int result = processor.getTotalPopulation();
        assertEquals(6000, result);


    }
    @Test
    public void testEmptyTotalPopOfZip(){
        Map<String, PopulationInsert> testMap = new HashMap<>();
        TotalPopZipCodesProcessor processor = new TotalPopZipCodesProcessor(testMap);
        int result = processor.getTotalPopulation();
        assertEquals(0, result);


    }
    @Test
    public void testTotalPopOfOnlyOneZip() {
        Map<String, PopulationInsert> testMap = new HashMap<>();
        testMap.put("10027", new PopulationInsert("10027", 1000));
        TotalPopZipCodesProcessor processor = new TotalPopZipCodesProcessor(testMap);
        int result = processor.getTotalPopulation();
        assertEquals(1000, result);
    }


}
