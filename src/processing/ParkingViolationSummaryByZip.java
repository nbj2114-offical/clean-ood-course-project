package processing;

import common.ParkingViolation;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.HashMap;
import java.util.Map;

public class ParkingViolationSummaryByZip implements Iterable<ParkingViolation> {

    // list that will store all violations
    private final List<ParkingViolation> violations = new ArrayList<>();

    /* Memoization cache:
    - the key is the zip code (String)
    - the value is the violation summary for that zipcode
    - If summarizeForZip("19104") is called multiple times
    - and the underlying data hasn't changed, we just reuse
    - the cached result instead of recomputing everything.

     */
    private final Map<String, ViolationSummary> cache = new HashMap<>();



    public void addViolation(ParkingViolation v) {
        if (v == null) {
            throw new IllegalArgumentException("violation cannot be null"); // defensive programming
        }
        violations.add(v);

        // Data has changed, so any previously cached summaries
        // may now be out of date. Simplest and safest approach:
        // clear the whole cache so future calls recompute.
        cache.clear();
    }

    @Override
    public Iterator<ParkingViolation> iterator() {
        return violations.iterator(); // iterator pattern
    }

    public static class ViolationSummary {
        private final int totalViolations;
        private final int totalFines;
        private final double averageFine;

        public ViolationSummary(int totalViolations, int totalFines, double averageFine) {
            this.totalViolations = totalViolations;
            this.totalFines = totalFines;
            this.averageFine = averageFine;
        }

        public int getTotalViolations() {
            return totalViolations;
        }

        public int getTotalFines() {
            return totalFines;
        }

        public double getAverageFine() {
            return averageFine;
        }
    }

    public ViolationSummary summarizeForZip(String zipCode) { //this is the method using memoization
        if (zipCode == null) {
            throw new IllegalArgumentException("zipCode cannot be null");
        }
        if (!zipCode.matches("\\d{5}")) { // checks that the ZIP code is exactly 5 numerical digits
            throw new IllegalArgumentException("zipCode must be 5 digits");
        }

        // MEMOIZATION:
        /*
        If we already ran the calculation for this ZIP code before and
        no new violations were added since then don’t loop through the
        entire list again just return the saved answer instantly

        essentially using memoization i can just compute the violations summary
        one time and then it'll be stored in the cache and every time it is asked
        for in the future we avoid having to do the computation again + it's ideal
        to use here because the dataset is final. in the event that a new violation
        is added the cache will be cleared and the code will have to recompute again
        to accommodate. However, it is seemingly unlikely given that we are working
        with a fixed dataset that will be the case.
         */
        ViolationSummary cached = cache.get(zipCode);
        if (cached != null) {
            return cached;
        }

        int count = 0;
        int totalFines = 0;

        for (ParkingViolation v : this) {
            if (!"PA".equals(v.getState())) {
                continue;
            }

            String vZip = v.getZip();
            if (vZip == null || !vZip.equals(zipCode)) {
                continue;
            }

            int fine = v.getFine();
            if (fine <= 0) {
                continue;
            }

            count++;
            totalFines += fine;
        }

        double avg = 0.0;
        if (count > 0) {
            avg = (double) totalFines / count;
        }

        ViolationSummary summary = new ViolationSummary(count, totalFines, avg);
        cache.put(zipCode, summary);
        return summary;
    }
}
