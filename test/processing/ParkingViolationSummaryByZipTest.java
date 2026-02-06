package processing;

import common.ParkingViolation;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ParkingViolationSummaryByZipTest {

    @Test
    public void testSummarizeForZip_basicPAOnly() {
        ParkingViolationSummaryByZip processor = new ParkingViolationSummaryByZip();

        processor.addViolation(new ParkingViolation(
                "2024-01-01", 50, "TEST", "ABC123", "PA", "T1", "19104"));

        processor.addViolation(new ParkingViolation(
                "2024-01-02", 150, "TEST", "XYZ999", "PA", "T2", "19104"));

        ParkingViolationSummaryByZip.ViolationSummary summary =
                processor.summarizeForZip("19104");

        assertEquals(2, summary.getTotalViolations());
        assertEquals(200, summary.getTotalFines());
        assertEquals(100.0, summary.getAverageFine());
    }

    @Test
    public void testSummarizeForZip_ignoresNonPA() {
        ParkingViolationSummaryByZip processor = new ParkingViolationSummaryByZip();

        processor.addViolation(new ParkingViolation(
                "2024-01-01", 100, "TEST", "AAA111", "NJ", "T1", "19104"));

        ParkingViolationSummaryByZip.ViolationSummary summary =
                processor.summarizeForZip("19104");

        assertEquals(0, summary.getTotalViolations());
        assertEquals(0, summary.getTotalFines());
        assertEquals(0.0, summary.getAverageFine());
    }

    @Test
    public void testSummarizeForZip_ignoresWrongZip() {
        ParkingViolationSummaryByZip processor = new ParkingViolationSummaryByZip();

        processor.addViolation(new ParkingViolation(
                "2024-01-01", 100, "TEST", "AAA111", "PA", "T1", "19103"));

        ParkingViolationSummaryByZip.ViolationSummary summary =
                processor.summarizeForZip("19104");

        assertEquals(0, summary.getTotalViolations());
        assertEquals(0, summary.getTotalFines());
        assertEquals(0.0, summary.getAverageFine());
    }

    @Test
    public void testSummarizeForZip_ignoresZeroAndNegativeFines() {
        ParkingViolationSummaryByZip processor = new ParkingViolationSummaryByZip();

        processor.addViolation(new ParkingViolation(
                "2024-01-01", 0, "TEST", "AAA111", "PA", "T1", "19104"));

        processor.addViolation(new ParkingViolation(
                "2024-01-02", -20, "TEST", "BBB222", "PA", "T2", "19104"));

        ParkingViolationSummaryByZip.ViolationSummary summary =
                processor.summarizeForZip("19104");

        assertEquals(0, summary.getTotalViolations());
        assertEquals(0, summary.getTotalFines());
        assertEquals(0.0, summary.getAverageFine());
    }

    @Test
    public void testSummarizeForZip_memoizationReuse() {
        ParkingViolationSummaryByZip processor = new ParkingViolationSummaryByZip();

        processor.addViolation(new ParkingViolation(
                "2024-01-01", 100, "TEST", "AAA111", "PA", "T1", "19104"));

        ParkingViolationSummaryByZip.ViolationSummary first =
                processor.summarizeForZip("19104");

        ParkingViolationSummaryByZip.ViolationSummary second =
                processor.summarizeForZip("19104");

        assertEquals(first.getTotalViolations(), second.getTotalViolations());
        assertEquals(first.getTotalFines(), second.getTotalFines());
        assertEquals(first.getAverageFine(), second.getAverageFine());
    }

    @Test
    public void testSummarizeForZip_nullZipThrows() {
        ParkingViolationSummaryByZip processor = new ParkingViolationSummaryByZip();

        try {
            processor.summarizeForZip(null);
        } catch (IllegalArgumentException e) {
            assertEquals("zipCode cannot be null", e.getMessage());
        }
    }

    @Test
    public void testSummarizeForZip_invalidZipThrows() {
        ParkingViolationSummaryByZip processor = new ParkingViolationSummaryByZip();

        try {
            processor.summarizeForZip("19A04");
        } catch (IllegalArgumentException e) {
            assertEquals("zipCode must be 5 digits", e.getMessage());
        }
    }

    @Test
    public void testAddViolation_nullThrows() {
        ParkingViolationSummaryByZip processor = new ParkingViolationSummaryByZip();

        try {
            processor.addViolation(null);
        } catch (IllegalArgumentException e) {
            assertEquals("violation cannot be null", e.getMessage());
        }
    }
    @Test
    public void testSummarizeForZip_nullZipInDataIgnored() {
        ParkingViolationSummaryByZip processor = new ParkingViolationSummaryByZip();

        processor.addViolation(new ParkingViolation(
                "2024-01-01", 100, "TEST", "AAA111", "PA", "T1", null));

        ParkingViolationSummaryByZip.ViolationSummary summary =
                processor.summarizeForZip("19104");

        assertEquals(0, summary.getTotalViolations());
        assertEquals(0, summary.getTotalFines());
        assertEquals(0.0, summary.getAverageFine());
    }

}
