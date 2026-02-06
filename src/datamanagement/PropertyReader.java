package datamanagement;

import common.CsvColumn;
import common.Property;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class PropertyReader {
    
    public List<Property> readProperties(String filename) throws IOException {

        List<Property> properties = new ArrayList<>();
        
        // System.out.println("Opening file: " + filename);
        // System.out.println();

        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String headerLine = reader.readLine();

            // System.out.println("Reading header: " + headerLine);
            // System.out.println();

            if (headerLine == null) {
                System.out.println("Header is empty!");
                return properties;
            }
            
            String[] headerColumns = headerLine.split(",");
            
            // System.out.println("Header columns: " + Arrays.toString(headerColumns));
            // System.out.println();

            // find the index of the columns using the CsvColumn enum
            int marketValueIndex = findColumnIndex(headerColumns, CsvColumn.MARKET_VALUE.getColumnName());
            int totalLivableAreaIndex = findColumnIndex(headerColumns, CsvColumn.TOTAL_LIVABLE_AREA.getColumnName());
            int zipCodeIndex = findColumnIndex(headerColumns, CsvColumn.ZIP_CODE.getColumnName());
            
            // System.out.println("market_value index: " + marketValueIndex);
            // System.out.println("total_livable_area index: " + totalLivableAreaIndex);
            // System.out.println("zip_code index: " + zipCodeIndex);
            // System.out.println();

            if (marketValueIndex == -1 || totalLivableAreaIndex == -1 || zipCodeIndex == -1) {
                throw new IOException("Required columns not found in CSV header");
            }
            
            int lineCount = 0;
            String line;
            while ((line = reader.readLine()) != null) {
                lineCount++;
                
                // System.out.println("Reading line #" + lineCount + ": " + line);
                // System.out.println();
                
                Property property = parsePropertyLine(line, marketValueIndex, totalLivableAreaIndex, zipCodeIndex);
                
                if (property != null) {
                    // System.out.println("Property created:");
                    // System.out.println("  ZIP Code: " + property.getZipCode());
                    // System.out.println("  Market Value: " + property.getMarketValue());
                    // System.out.println("  Total Livable Area: " + property.getTotalLivableArea());
                } else {
                    // System.out.println("Property creation failed (returned null)");
                }
                // System.out.println(); 
                if (property != null) {
                    properties.add(property);
                }
            }
            
            // System.out.println("Total number of properties: " + properties.size());
        
        }
        
        return properties;
    }
    private int findColumnIndex(String[] headerColumns, String columnName) {
        
        // System.out.println("Finding column: " + columnName);
        for (int i = 0; i < headerColumns.length; i++) {
            String trimmedColumn = headerColumns[i].trim();
            if (trimmedColumn.equals(columnName)) {
                // System.out.println("Index: " + i);
                return i;
            }
        }
        // System.out.println("Not found");
        return -1;
    }
    
    private Property parsePropertyLine(String line, int marketValueIndex, 
                                       int totalLivableAreaIndex, int zipCodeIndex) {
        String[] columns = line.split(",");
        
        String zipCode = normalizeZipCode(columns[zipCodeIndex]);
        Double marketValue = parsePositiveDouble(columns[marketValueIndex]);
        Double totalLivableArea = parsePositiveDouble(columns[totalLivableAreaIndex]);
        
        return new Property(marketValue, totalLivableArea, zipCode);
    }
    
    private String normalizeZipCode(String zipCodeString) {
        if (zipCodeString == null || zipCodeString.trim().isEmpty()) {
            return null;
        }
        String normalized = zipCodeString.trim();
        return normalized.length() >= 5 ? normalized.substring(0, 5) : normalized;
    }
    
    private Double parsePositiveDouble(String valueString) {
        if (valueString == null || valueString.trim().isEmpty()) {
            return null;
        }
        String trimmed = valueString.trim();
        try {
            double value = Double.parseDouble(trimmed);
            return value > 0 ? value : null;
        } catch (NumberFormatException e) {
            return null;
        }
    }
}

