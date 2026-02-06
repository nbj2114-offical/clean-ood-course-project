package datamanagement;

import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import common.ParkingViolation;
import common.DataFormatException;

public class JSONViolationReader {

    public List<ParkingViolation> readJSON(String fileName) {
        List<ParkingViolation> list = new ArrayList<>();

        // defensive programming for: null or empty filename
        if (fileName == null || fileName.isEmpty()) {
            System.err.println("JSON file name is null or empty.");
            return list;
        }

        try (FileReader reader = new FileReader(fileName)) {
            JSONArray arr = (JSONArray) new JSONParser().parse(reader); //create a JSON object to read JSON file

            for (Object obj : arr) {
                try {
                    JSONObject json = (JSONObject) obj;

                    String timestamp = (String) json.get("date");
                    Long fineLong = (Long) json.get("fine");
                    int fine = (fineLong == null) ? 0 : fineLong.intValue();

                    String desc = (String) json.get("violation");
                    String vehicle = (String) json.get("plate_id");
                    String state = (String) json.get("state");
                    String ticket = String.valueOf(json.get("ticket_number"));
                    String zip = (String) json.get("zip_code");

                    if (timestamp == null || desc == null || vehicle == null) {
                        throw new DataFormatException("JSON row missing required fields.");
                    }

                    list.add(new ParkingViolation(
                            timestamp, fine, desc, vehicle, state, ticket, zip
                    ));

                } catch (DataFormatException e) {
                    System.err.println("Skipping JSON row: " + e.getMessage());
                } catch (ClassCastException e) {
                    System.err.println("Skipping JSON row with wrong data type.");
                }
            }

        } catch (Exception e) {
            System.err.println("Error reading JSON: " + e.getMessage());
        }

        return list;
    }
}
