/*Main.java differs from UI code because it puts the system together, so it creates the data management
objects, ProjectProcessor, and the UI. main() also offers the entry point, so Main.java belongs
in the presentation tier at the top of the application
*/
import processing.ProjectProcessor;
import datamanagement.PropertyReader;
import datamanagement.PopulationData;
import datamanagement.CSVViolationReader;
import datamanagement.JSONViolationReader;

import java.io.File;
import java.util.Map;
import java.util.Scanner;

public class Main {
    private final ProjectProcessor processor;  // UI talks only to the processing tier
    private Scanner scanner;
    private boolean running;

    // UI constructor takes the processor (presentation -> processing)
    public Main(ProjectProcessor processor) {
        this.processor = processor;
    }

    public static void main(String[] args) {
        if (args.length != 4) {
            System.err.println("Error: Incorrect number of runtime arguments.");
            System.exit(1);
        }

        String format = args[0];
        String parkingFile = args[1];
        String propertyFile = args[2];
        String populationFile = args[3];

        File propertyFileObj = new File(propertyFile);
        if (!propertyFileObj.exists() || !propertyFileObj.canRead()) {
            System.err.println("Error: Property values file cannot be opened.");
            System.exit(1);
        }

        // Data management objects stay in main, not in UI 
        PropertyReader propertyReader = new PropertyReader();
        PopulationData populationData = new PopulationData();
        CSVViolationReader csvReader = new CSVViolationReader();
        JSONViolationReader jsonReader = new JSONViolationReader();

        // Processing tier object that coordinates everything
        ProjectProcessor processor = new ProjectProcessor(propertyReader, populationData, csvReader, jsonReader);

        // Load all data once before starting the UI
        try {
            processor.load(format, parkingFile, propertyFile, populationFile);
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.err.println(e.getMessage());
            System.exit(1);
        }

        // Start UI
        Main menu = new Main(processor);
        menu.start();
    }

    public void start() {
        scanner = new Scanner(System.in);
        running = true;

        while (running) {
            displayMenu();
            String input = scanner.nextLine().trim();
            handleInput(input);
        }

        scanner.close();
    }

    private void displayMenu() {
        System.out.println("\n========== Main Menu ==========");
        System.out.println("1. Total Population for All ZIP Codes");
        System.out.println("2. Fines Per Capita");
        System.out.println("3. Average Residential Market Value");
        System.out.println("4. Average Residential Total Livable Area");
        System.out.println("5. Residential Market Value Per Capita");
        System.out.println("6. Total livable area per capita for a ZIP Code");
        System.out.println("7. Parking Violation Summary by ZIP Code");
        System.out.println("0. Exit");
        System.out.println("===============================");
        System.out.print("Select option: ");
    }

    private void handleInput(String input) {
        switch (input) {
            case "1":
                handleOption1();
                break;
            case "2":
                handleOption2();
                break;
            case "3":
                handleOption3();
                break;
            case "4":
                handleOption4();
                break;
            case "5":
                handleOption5();
                break;
            case "6":
                handleOption6();
                break;
            case "7":
                handleOption7();
                break;
            case "0":
                handleExit();
                break;
            default:
                System.out.println("Invalid option.");
                break;
        }
    }

    // Menu option 1
    private void handleOption1() {
        int total = processor.getTotalPopulationAllZips();
        System.out.println("Total population: " + total);
    }

    // Menu option 2 
    private void handleOption2() {
        Map<String, Double> finesPerCapita = processor.getFinesPerCapitaByZip();

        if (finesPerCapita == null || finesPerCapita.isEmpty()) {
            System.out.println("No data available.");
            return;
        }

        finesPerCapita.entrySet().stream()
                .sorted(Map.Entry.comparingByKey())  // ascending ZIP order
                .forEach(entry -> {
                    String zip = entry.getKey();
                    double value = entry.getValue();
                    System.out.printf("%s %.4f%n", zip, value); // 4 decimals, rounded, trailing zeros
                });
    }

    // Menu option 3 
    private void handleOption3() {
        System.out.print("Enter ZIP Code: ");
        String zip = scanner.nextLine().trim();

        int result = processor.getAverageMarketValue(zip);
        System.out.println(result);
    }

    // Menu option 4 
    private void handleOption4() {
        System.out.print("Enter ZIP Code: ");
        String zip = scanner.nextLine().trim();

        int result = processor.getAverageTotalLivableArea(zip);
        System.out.println(result);
    }

    // Menu option 5 
    private void handleOption5() {
        System.out.print("Enter ZIP Code: ");
        String zip = scanner.nextLine().trim();

        int result = processor.getResidentialMarketValuePerCapita(zip);
        System.out.println(result);
    }

    // Menu option 6 
    private void handleOption6() {
        System.out.print("Enter ZIP Code: ");
        String zip = scanner.nextLine().trim();

        int result = processor.getTotalLivableAreaPerCapita(zip);
        System.out.println("Livable area per capita: " + result);
    }

    // Menu option 7
    private void handleOption7() {
        System.out.print("Enter a 5-digit ZIP Code: ");
        String zip = scanner.nextLine().trim();

        // checks that the ZIP code is exactly 5 digits (0–9) with no letters or symbols
        if (!zip.matches("\\d{5}")) {
            System.out.println("Invalid ZIP Code.");
            return;
        }

        var summary = processor.getViolationSummaryForZip(zip);

        if (summary.getTotalViolations() == 0) {
            System.out.println("No violations found for ZIP Code " + zip + ".");
            return;
        }

        System.out.println("Summary for ZIP Code: " + zip);
        System.out.println("Total violations: " + summary.getTotalViolations());
        System.out.println("Total fines: " + summary.getTotalFines());
        System.out.printf("Average fine: %.2f%n", summary.getAverageFine());
    }

    private void handleExit() {
        System.out.println("Exiting program...");
        running = false;
    }
}
