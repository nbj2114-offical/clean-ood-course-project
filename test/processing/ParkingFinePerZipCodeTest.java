package processing;

import common.ParkingViolation;
import common.PopulationInsert;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ParkingFinePerZipCodeTest {

    @Test
    public void testFinesPerCapitaBasic() {

        ParkingFinePerZipCode processor = new ParkingFinePerZipCode();

        processor.addViolation(new ParkingViolation(
                "2024-01-01", 50, "TEST", "ABC123", "PA", "T1", "19104"));

        processor.addViolation(new ParkingViolation(
                "2024-01-02", 150, "TEST", "XYZ999", "PA", "T2", "19104"));

        processor.addViolation(new ParkingViolation(
                "2024-01-03", 100, "TEST", "LMN555", "PA", "T3", "19103"));

        Map<String, PopulationInsert> pop = new HashMap<>();
        pop.put("19104", new PopulationInsert("19104", 1000));
        pop.put("19103", new PopulationInsert("19103", 500));

        Map<String, Double> result =
                processor.calculateFinesPerCapita(pop);

        assertEquals(2, result.size());
        assertEquals(0.2, result.get("19104"), 0.000000001);
        assertEquals(0.2, result.get("19103"), 0.000000001);
    }

    @Test
    public void testIgnoreNonPAAndNullZip() {

        ParkingFinePerZipCode processor = new ParkingFinePerZipCode();

        processor.addViolation(new ParkingViolation(
                "2024-01-01", 100, "TEST", "AAA", "NJ", "T1", "19104"));

        processor.addViolation(new ParkingViolation(
                "2024-01-02", 200, "TEST", "BBB", "PA", "T2", null));

        Map<String, PopulationInsert> pop = new HashMap<>();
        pop.put("19104", new PopulationInsert("19104", 1000));

        Map<String, Double> result =
                processor.calculateFinesPerCapita(pop);

        assertEquals(0, result.size());
    }

    @Test
    public void testIgnoreMissingPopulation() {

        ParkingFinePerZipCode processor = new ParkingFinePerZipCode();

        processor.addViolation(new ParkingViolation(
                "2024-01-01", 100, "TEST", "ABC", "PA", "T1", "19199"));

        Map<String, PopulationInsert> pop = new HashMap<>();

        Map<String, Double> result =
                processor.calculateFinesPerCapita(pop);

        assertEquals(0, result.size());
    }

    @Test
    public void testIgnoreZeroFineAndZeroPopulation() {

        ParkingFinePerZipCode processor = new ParkingFinePerZipCode();

        processor.addViolation(new ParkingViolation(
                "2024-01-01", 0, "TEST", "AAA", "PA", "T1", "19101"));

        processor.addViolation(new ParkingViolation(
                "2024-01-02", 200, "TEST", "BBB", "PA", "T2", "19102"));

        Map<String, PopulationInsert> pop = new HashMap<>();
        pop.put("19101", new PopulationInsert("19101", 1000));
        pop.put("19102", new PopulationInsert("19102", 0));

        Map<String, Double> result =
                processor.calculateFinesPerCapita(pop);

        assertEquals(0, result.size());
    }

    @Test
    public void testEmptyViolations() {

        ParkingFinePerZipCode processor = new ParkingFinePerZipCode();

        Map<String, PopulationInsert> pop = new HashMap<>();
        pop.put("19104", new PopulationInsert("19104", 1000));

        Map<String, Double> result =
                processor.calculateFinesPerCapita(pop);

        assertEquals(0, result.size());
    }
    @Test
    public void testIgnoreBlankZip() {
        ParkingFinePerZipCode processor = new ParkingFinePerZipCode();

        // test should hit zip.isBlank() branch that was yellow previously
        processor.addViolation(new ParkingViolation(
                "2024-01-01", 100, "TEST", "AAA111", "PA", "T1", ""));

        Map<String, PopulationInsert> pop = new HashMap<>();
        pop.put("", new PopulationInsert("", 1000)); // even with population, it should be ignored

        Map<String, Double> result =
                processor.calculateFinesPerCapita(pop);

        assertEquals(0, result.size());
    }
}
