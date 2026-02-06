package datamanagement;

import common.ParkingViolation;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import common.DataFormatException;

//csv --> comma separated values *so we need to remove the commas in the csv files*
public class CSVViolationReader {

    public List<ParkingViolation> readCSV(String fileName) {
        List<ParkingViolation> list = new ArrayList<>();

        if (fileName == null || fileName.isEmpty()) { //defensive programming
            System.err.println("CSV file name is null or empty.");
            return list;
        }

        File file = new File(fileName);
        if (!file.exists() || !file.canRead()) {
            System.err.println("CSV file: " + fileName + " cannot be opened.");
            return list;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;

            while ((line = br.readLine()) != null) {
                try {
                    String[] parts = line.split(","); //should return array with no commas
                    if (parts.length != 7) {
                        throw new DataFormatException("CSV row does not have all 7 fields."); //defensive programming
                    }
                    //index of the string array called parts that represents one CSV row

                    String timestamp = parts[0].trim();
                    int fine = Integer.parseInt(parts[1].trim()); //convert CSV string into int data type
                    String desc = parts[2].trim();
                    String vehicle = parts[3].trim();
                    String state = parts[4].trim();
                    String ticket = parts[5].trim();
                    String zip = parts[6].trim();

                    //create new ParkingViolation object for each row that holds each of the 7 values
                    list.add(new ParkingViolation(
                            timestamp, fine, desc, vehicle, state, ticket, zip
                    ));

                } catch (NumberFormatException | DataFormatException e) {
                    System.err.println("Skipping incorrect CSV row: " + e.getMessage());
                } //NumberFormatException if .parseInt fails to convert String into int
            }

        } catch (IOException e) {
            System.err.println("Error reading CSV: " + e.getMessage());
        }

        return list;
    }
}
