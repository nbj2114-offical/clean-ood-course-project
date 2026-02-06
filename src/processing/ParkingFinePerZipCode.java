package processing;

import common.ParkingViolation;
import common.PopulationInsert;
import datamanagement.PopulationData;

import java.util.*;


public class ParkingFinePerZipCode implements Iterable<ParkingViolation> {

    List<ParkingViolation> violations = new ArrayList<>();

    public void addViolation(ParkingViolation v) {
        violations.add(v); // add iterated items to violations ArrayList
    }

    @Override
    public Iterator<ParkingViolation> iterator() {
        return violations.iterator();   //using the iterator design pattern
    }

    private Map<String, Double> calculateTotalFinesByZip() {
        Map<String, Double> totals = new HashMap<>();

        for (ParkingViolation v : this) {       // uses iterator()
            if (!"PA".equals(v.getState())) { //references the getState method from ParkingViolation.java
                continue;
            }

            String zip = v.getZip(); //references the getZip method from ParkingViolation.java
            if (zip == null || zip.isBlank()) {
                continue;
            }

            double fine = v.getFine();  //references the getState method from ParkingViolation.java

            double current = totals.getOrDefault(zip, 0.0);
            totals.put(zip, current + fine); /* adds information to map if zipcode doesn't already exist
            if zipcode does exist, it will add the current fine amount to the new one that has just been
            introduced (essentially will update the zipcode entry)*/
        }

        return totals;
    }

    //finding the fines per capita/zipcode for Menu Option 2:
    public Map<String, Double> calculateFinesPerCapita(
            Map<String, PopulationInsert> populationByZip) {

        Map<String, Double> totalFines = calculateTotalFinesByZip();
        Map<String, Double> finesPerCapita = new TreeMap<>();  // sorted by ZIP

        for (Map.Entry<String, Double> entry : totalFines.entrySet()) {
            String zip = entry.getKey();
            double fines = entry.getValue();

            // Look up this ZIP in the population map
            PopulationInsert record = populationByZip.get(zip);
            if (record == null) {
                continue;  // no population entry → skip
            }

            int pop = record.getPopulation();   // pop for population

            if (fines == 0.0 || pop <= 0) {
                continue;  // ignore ZIPs with 0 fines or 0 population
            }

            double perCapita = fines / pop;
            finesPerCapita.put(zip, perCapita);
        }

        return finesPerCapita;
    }
}