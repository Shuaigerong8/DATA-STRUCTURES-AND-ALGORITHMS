package Boundary;

import ADT.*;
import Entity.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import utility.ClearScreen;

public class GenerateReportUI {

    public GenerateReportUI() {
    }

    //-----------------------------GENERATE DONOR SUMMARY REPORT---------------------------------------
    public void displayTop3DonorsReport(ListInterface<Donor> donors) {
        if (donors.isEmpty()) {
            System.out.println("No donors available for the report.");
            return;
        }
        ClearScreen.clearScreen();
        System.out.println("\n====================================================================================================================================================");
        System.out.println("                                                     CHARITY CENTRE MANAGEMENT SYSTEM");
        System.out.println("                                                         DONOR MANAGEMENT SYSTEM");

        System.out.println("\n                                                          TOP 3 DONOR REPORT");
        System.out.println("                                                         -----------------------\n");

        printTime();

        for (Donor donor : donors) {
            System.out.printf("\nDonor ID: %s, Name: %s, Total Donations: %d%n", donor.getDonorID(), donor.getName(), donor.getDonations().size());

            QueueInterface<Donation> donations = donor.getDonations();
            if (!donations.isEmpty()) {
                System.out.printf("%-15s %-25s %-20s %-10s%n", "Donation ID", "Item Name", "Category", "Quantity");
                for (int j = 0; j < donations.size(); j++) {
                    Donation donation = donations.getElementAt(j);
                    System.out.printf("%-15s %-25s %-20s %-10s%n", donation.getDonationID(), donation.getItemName(), donation.getCategory(), donation.getQuantity());
                }
            } else {
                System.out.println("No donations found for this donor.");
            }
        }
        System.out.println("\n\n                                                     END OF THE TOP 3 DONOR REPORT");
        System.out.println("\n====================================================================================================================================================");
        ClearScreen.clearScreen();

    }

    public void displayDonorSummary(int totalDonors, DictionaryInterface<String, Integer> categoryCount, DictionaryInterface<String, Integer> typeCount, double avgDonationsPerDonor, int totalDonations, Donor topDonor, int maxDonations) {
        ClearScreen.clearScreen();
        System.out.println("\n====================================================================================================================================================");
        System.out.println("                                                     CHARITY CENTRE MANAGEMENT SYSTEM");
        System.out.println("                                                         DONOR MANAGEMENT SYSTEM");

        System.out.println("\n                                                        DONOR SUMMARY REPORT");
        System.out.println("                                                         -----------------------\n");

        printTime();

        System.out.println("Total Donors: " + totalDonors);

        System.out.println("\nDonors by Category:");
        categoryCount.forEach((category, count) -> System.out.printf("  %s: %d%n", category, count));

        System.out.println("\nDonors by Type:");
        typeCount.forEach((type, count) -> System.out.printf("  %s: %d%n", type, count));

        System.out.printf("\nAverage Donation per Donor: %.2f (%d donations total)%n", avgDonationsPerDonor, totalDonations);

        if (topDonor != null) {
            System.out.printf("Top Donor: %s with %d donations.%n", topDonor.getName(), maxDonations);
        } else {
            System.out.println("No donations found.");
        }

        System.out.println("\n\n                                                    END OF DONOR SUMMARY REPORT");
        System.out.println("\n====================================================================================================================================================");
        ClearScreen.clearScreen();
    }

    //-----------------------------GENERATE DONATION SUMMARY REPORT---------------------------------------
    public void displayItemAndCategoryQuantities(String[] itemNames, int[] itemQuantities, int uniqueItems,
            String[] categories, int[] categoryQuantities, int uniqueCategories) {
        System.out.println("\n====================================================================================================================================================");
        System.out.println("                                                     CHARITY CENTRE MANAGEMENT SYSTEM");
        System.out.println("                                                        DONATION MANAGEMENT SYSTEM");

        System.out.println("\n                                                TOTAL NUMBER OF DONATION SUMMARY REPORT");
        System.out.println("                                               ----------------------------------------------\n");

        printTime();
        System.out.println("\n======================================================================");
        System.out.println("                            Item-wise Quantities");
        System.out.println("======================================================================");
        System.out.printf("%-33s | %-14s%n", "Item Name", "Total Quantity");
        System.out.println("--------------------------------- | --------------");

        for (int i = 0; i < uniqueItems; i++) {
            System.out.printf("%-33s | %-14d%n", itemNames[i], itemQuantities[i]);
        }

        // Print category-wise quantities
        System.out.println("\n======================================================================");
        System.out.println("                           Category-wise Quantities");
        System.out.println("======================================================================");
        System.out.printf("%-33s | %-14s%n", "Category", "Total Quantity");
        System.out.println("--------------------------------- | --------------");

        for (int i = 0; i < uniqueCategories; i++) {
            System.out.printf("%-33s | %-14d%n", categories[i], categoryQuantities[i]);
        }
        System.out.println("\n\n                                             END OF TOTAL NUMBER OF DONATION SUMMARY REPORT");
        System.out.println("\n====================================================================================================================================================");

    }

    public void displayTop5DonatedItemsReport(String[] itemNames, int[] itemCounts, int top5) {
        System.out.println("\n====================================================================================================================================================");
        System.out.println("                                                     CHARITY CENTRE MANAGEMENT SYSTEM");
        System.out.println("                                                         DONATION MANAGEMENT SYSTEM");

        System.out.println("\n                                                        TOP 5 DONATED ITEMS REPORT");
        System.out.println("                                                      ------------------------------\n");

        printTime();

        System.out.println("\n================================");
        System.out.println("    Top 5 Most Donated Items");
        System.out.println("================================");
        for (int i = 0; i < top5; i++) {
            System.out.println("Item: " + itemNames[i] + ", Quantity: " + itemCounts[i]);
        }

        System.out.println("\n\n                                             END OF TOP 5 DONATED ITEMS SUMMARY REPORT");
        System.out.println("\n====================================================================================================================================================");
    }

    private void printTime() {
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("EEEE, d MMMM yyyy, hh:mma");
        String formattedDateTime = now.format(formatter);
        System.out.println("Generated at: " + formattedDateTime);
    }

}
