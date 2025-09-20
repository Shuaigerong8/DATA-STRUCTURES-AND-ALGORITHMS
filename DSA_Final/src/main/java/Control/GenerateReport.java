package Control;

import ADT.*;
import Boundary.GenerateReportUI;
import Data.Data;
import Entity.*;
import java.util.Iterator;
import utility.ClearScreen;

public class GenerateReport {

    private final GenerateReportUI generateReportUI;
    private ListInterface<Donor> donorList = Data.donorList;
    private QueueInterface<Donation> donationQueue = Data.donationQueue;

    public GenerateReport(GenerateReportUI generateReportUI) {
        this.generateReportUI = generateReportUI;
    }

    public void generateTop3DonorsReport() {
        ListInterface<Donor> donors = donorList;

        if (donors.isEmpty()) {
            System.out.println("No donors found.");
            return;
        }

        // Sort donors by number of donations (descending order)
        donors.sort((donor1, donor2) -> Integer.compare(donor2.getDonations().size(), donor1.getDonations().size()));

        int maxDonors = Math.min(donors.size(), 3); // Limit to top 3 donors

        // Create a sublist of the top 3 donors
        ListInterface<Donor> topDonors = new LinkedList<>();
        for (int i = 0; i < maxDonors; i++) {
            topDonors.add(donors.get(i));
        }

        // Pass the list of top donors to the UI method for display
        generateReportUI.displayTop3DonorsReport(topDonors);
    }

    public void generateDonorSummary() {
        int totalDonors = donorList.size();
        int totalDonations = 0;
        int maxDonations = 0;
        Donor topDonor = null;

        DictionaryInterface<String, Integer> categoryCount = new HashMap<>();
        DictionaryInterface<String, Integer> typeCount = new HashMap<>();

        for (Donor donor : donorList) {
            QueueInterface<Donation> donations = donor.getDonations();
            int donationCount = donations.size();

            totalDonations += donationCount;

            if (donationCount > maxDonations) {
                maxDonations = donationCount;
                topDonor = donor;
            }

            // Normalize category and type to lowercase for case-insensitive comparison
            String category = donor.getCategory().toLowerCase();
            String type = donor.getType().toLowerCase();

            // Increment the count for the category and type
            categoryCount.put(category, categoryCount.getOrDefault(category, 0) + 1);
            typeCount.put(type, typeCount.getOrDefault(type, 0) + 1);
        }

        double avgDonationsPerDonor = totalDonors > 0 ? (double) totalDonations / totalDonors : 0;

        generateReportUI.displayDonorSummary(totalDonors, categoryCount, typeCount, avgDonationsPerDonor, totalDonations, topDonor, maxDonations);
    }

    // ------------------------ GENERATE TOTAL DONATION REPORT ------------------------
    public void generateTotalDonationReport(QueueInterface<Donation> donationQueue) {
        if (donationQueue.isEmpty()) {
            System.out.println("No donations available to generate a report.");
            return;
        }

        Donation[] donations = new Donation[donationQueue.size()];
        Iterator<Donation> iterator = donationQueue.getIterator();

        int index = 0;
        while (iterator.hasNext()) {
            donations[index++] = iterator.next();
        }

        String[] itemNames = new String[donations.length];
        int[] itemQuantities = new int[donations.length];
        int uniqueItems = 0;

        String[] categories = new String[donations.length];
        int[] categoryQuantities = new int[donations.length];
        int uniqueCategories = 0;

        for (int i = 0; i < donations.length; i++) {
            Donation donation = donations[i];

            boolean itemFound = false;
            for (int j = 0; j < uniqueItems; j++) {
                if (itemNames[j].equals(donation.getItemName())) {
                    itemQuantities[j] += parseQuantity(donation.getQuantity());
                    itemFound = true;
                    break;
                }
            }
            if (!itemFound) {
                itemNames[uniqueItems] = donation.getItemName();
                itemQuantities[uniqueItems] = parseQuantity(donation.getQuantity());
                uniqueItems++;
            }

            boolean categoryFound = false;
            for (int j = 0; j < uniqueCategories; j++) {
                if (categories[j].equals(donation.getCategory())) {
                    categoryQuantities[j] += parseQuantity(donation.getQuantity());
                    categoryFound = true;
                    break;
                }
            }
            if (!categoryFound) {
                categories[uniqueCategories] = donation.getCategory();
                categoryQuantities[uniqueCategories] = parseQuantity(donation.getQuantity());
                uniqueCategories++;
            }
        }

        // Call the display method to show the results
        generateReportUI.displayItemAndCategoryQuantities(itemNames, itemQuantities, uniqueItems, categories, categoryQuantities, uniqueCategories);
    }

    private int parseQuantity(String quantityStr) {
        try {
            return Integer.parseInt(quantityStr);
        } catch (NumberFormatException e) {
            System.out.println("Invalid quantity: " + quantityStr + ". Defaulting to 0.");
            return 0;
        }
    }

    // ------------------------ GENERATE TOP 5 DONATED ITEMS REPORT ------------------------
    public void generateTop5DonatedItemsReport() {
        if (donationQueue.isEmpty()) {
            System.out.println("No donations available to generate a report.");
            return;
        }

        Donation[] donations = new Donation[donationQueue.size()];
        Iterator<Donation> iterator = donationQueue.getIterator();

        int index = 0;
        while (iterator.hasNext()) {
            donations[index++] = iterator.next();
        }

        String[] itemNames = new String[donations.length];
        int[] itemCounts = new int[donations.length];
        int uniqueItems = 0;

        for (int i = 0; i < donations.length; i++) {
            Donation donation = donations[i];
            String itemName = donation.getItemName();
            boolean found = false;

            for (int j = 0; j < uniqueItems; j++) {
                if (itemNames[j].equals(itemName)) {
                    itemCounts[j]++;
                    found = true;
                    break;
                }
            }

            if (!found) {
                itemNames[uniqueItems] = itemName;
                itemCounts[uniqueItems] = 1;
                uniqueItems++;
            }
        }

        for (int i = 0; i < uniqueItems - 1; i++) {
            for (int j = i + 1; j < uniqueItems; j++) {
                if (itemCounts[i] < itemCounts[j]) {
                    int tempCount = itemCounts[i];
                    itemCounts[i] = itemCounts[j];
                    itemCounts[j] = tempCount;

                    String tempName = itemNames[i];
                    itemNames[i] = itemNames[j];
                    itemNames[j] = tempName;
                }
            }
        }

        int top5 = Math.min(5, uniqueItems);
        generateReportUI.displayTop5DonatedItemsReport(itemNames, itemCounts, top5);
    }
}
