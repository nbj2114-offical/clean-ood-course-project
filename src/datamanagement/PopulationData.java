package datamanagement;

import common.PopulationInsert;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashMap;
import java.util.Scanner;
import java.util.Map;

public class PopulationData {
    public Map<String, PopulationInsert> readPopulationData(String filename){
        if(filename == null){
            throw new IllegalArgumentException();
        }
        File file = new File(filename);
        if(!file.canRead() || !file.exists()){
            throw new IllegalStateException();
        }
        Scanner scanner = null;
        try{
            scanner = new Scanner(file);
        }catch(FileNotFoundException e){
            throw new IllegalStateException(e);
        }
        Map<String, PopulationInsert> map = new HashMap<>();

        while(scanner.hasNextLine()){
            String line = scanner.nextLine();
            if(line == null) continue;
            if(line.isEmpty()) continue;

            String[] parts = line.split(" ");
            if(parts.length < 2) continue;

            String zip = parts[0];
            String pop = parts[1];

            if(zip == null) continue;
            if(zip.isEmpty()) continue;
            if(zip.length() != 5) continue;
            if(!allDigits(zip)) continue;

            int population;
            try {
                population = Integer.parseInt(pop);
            } catch (NumberFormatException e) {
                continue;
            }
            if(population <= 0) continue;

            map.put(zip, new PopulationInsert(zip, population));
        }
        assert map != null;
        return map;
    }

    private boolean allDigits(String text){
        for(int i = 0; i < text.length(); i++) {
            if(!Character.isDigit(text.charAt(i))){
                return false;
            }
        }
        return true;
    }
}