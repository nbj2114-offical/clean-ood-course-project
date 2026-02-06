package presentation;

import processing.ProjectProcessor;
import processing.ParkingViolationSummaryByZip;

import java.util.Map;
import java.util.Scanner;

public class UI {

    private final ProjectProcessor processor;
    private final Scanner scanner;
    private boolean running;

    public UI(ProjectProcessor processor) {
        this.processor = processor;
        this.scanner = new Scanner(System.in);
        this.running = true;
    }

    public void start() {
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
        System.out.println("6. Total Livable Area Per Capita");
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
                System.out.println("Invalid menu option.");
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

        if (finesPerCapita.isEmpty()) {
            System.out.println("No data available.");
            return;
        }

        finesPerCapita.forEach((zip, value) ->
                System.out.printf("%s %.4f%n", zip, value)
        );
    }

    // Menu option 3
    private void handleOption3() {
        String zip = promptZip();
        int result = processor.getAverageMarketValue(zip);
        System.out.println(result);
    }

    // Menu option 4
    private void handleOption4() {
        String zip = promptZip();
        int result = processor.getAverageTotalLivableArea(zip);
        System.out.println(result);
    }

    // Menu option 5
    private void handleOption5() {
        String zip = promptZip();
        int result = processor.getResidentialMarketValuePerCapita(zip);
        System.out.println(result);
    }

    // Menu option 6
    private void handleOption6() {
        String zip = promptZip();
        int result = processor.getTotalLivableAreaPerCapita(zip);
        System.out.println(result);
    }

    // Menu option 7
    private void handleOption7() {
        String zip = promptZip();

        ParkingViolationSummaryByZip.ViolationSummary summary =
                processor.getViolationSummaryForZip(zip);

        if (summary.getTotalViolations() == 0) {
            System.out.println("No violations found for ZIP Code " + zip + ".");
            return;
        }

        System.out.println("Summary for ZIP Code " + zip + ":");
        System.out.println("Total violations: " + summary.getTotalViolations());
        System.out.println("Total fines: " + summary.getTotalFines());
        System.out.printf("Average fine: %.2f%n", summary.getAverageFine());
    }

    private void handleExit() {
        System.out.println("Exiting program...");
        running = false;
    }

    // Helper method for ZIP input + validation
    private String promptZip() {
        System.out.print("Enter a 5-digit ZIP Code: ");
        String zip = scanner.nextLine().trim();

        if (!zip.matches("\\d{5}")) {
            System.out.println("Invalid ZIP Code.");
            return "";
        }
        return zip;
    }
}
