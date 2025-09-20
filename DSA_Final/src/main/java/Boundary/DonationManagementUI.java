package Boundary;

import Control.DonationControl;
import Control.DonorController;
import Control.GenerateReport;
import Entity.*;
import java.util.Scanner;
import utility.ClearScreen;

public class DonationManagementUI {

    private DonorController donorController;
    private DonationControl donationControl;
    private GenerateReport generateReport;
    private Scanner scanner;

    public DonationManagementUI(DonationControl donationControl, DonorController donorController, GenerateReport generateReport) {
        this.donationControl = donationControl;
        this.donorController = donorController;
        this.generateReport = generateReport;
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        boolean exit = false;
        while (!exit) {
            displayMenu();
            int choice = getValidOption(1, 10);

            switch (choice) {
                case 1:
                    System.out.print("Enter Donor ID: ");
                    String donorID = scanner.nextLine();
                    addDonation(donorID);
                    break;
                case 2:
                    removeDonation();
                    break;
                case 3:
                    searchDonation();
                    break;
                case 4:
                    amendDonation();
                    break;
                case 5:
                    listDonationsByDonor();
                    break;
                case 6:
                    System.out.println("\n==========================================================================");
                    System.out.println("                              List All Donations                          ");
                    System.out.println("==========================================================================");
                    donationControl.listAllDonations(true);
                    break;
                case 7:
                    filterDonations();
                    break;
                case 8:
                    generateReport.generateTotalDonationReport((donationControl.getDonationQueue()));
                    break;
                case 9:
                    generateReport.generateTop5DonatedItemsReport();
                    break;
                case 10:
                    exit = true;
                    ClearScreen.clearScreen();
                    break;
                default:
                    System.out.println("Invalid option. Please try again./nEnter your choice (1-10): ");
            }
        }
    }

    private void displayMenu() {
        System.out.println("\n==========================================================================");
        System.out.println("                           Donation Management System                        ");
        System.out.println("==========================================================================");
        System.out.println("1. Add Donation");
        System.out.println("2. Remove Donation");
        System.out.println("3. Search Donation");
        System.out.println("4. Amend Donation");
        System.out.println("5. List Donations by Donor");
        System.out.println("6. List All Donations");
        System.out.println("7. Filter Donations");
        System.out.println("8. Generate Total Number Of Donation Summary Report");
        System.out.println("9. Generate Top5 Donated Items Report");
        System.out.println("10. Exit");
        System.out.print("Enter your choice (1-10): ");
    }

    public void addDonation(String donorID) {
        System.out.println("\n==========================================================================");
        System.out.println("                            Add Donation for Donor                        ");
        System.out.println("==========================================================================");
        Donor donor = donationControl.findDonorInQueue(donorID);
        if (donor == null) {
            System.out.println("Donor not found. Please provide a valid donor ID.");
            return;
        }

        boolean continueAdding = true;
        while (continueAdding) {
            String category = selectCategory();
            String itemName = "";
            if (!category.equals("Money")) {
                itemName = selectItemName(category);
            } else {
                itemName = "Money";
                System.out.println("Quantity will represent the amount of money.");
            }

            String quantity = getValidQuantity();
            // Create the donation and add it to the donor and central donation list
            Donation donation = donationControl.addDonation(donor, itemName, category, quantity);

            // Add the donation to the donor's personal list
            donor.addDonation(donation);
            continueAdding = askToContinue();
        }
    }

    private String selectCategory() {
        String[] categories = {"Clothing", "Food", "Stationery", "Money"};
        int categoryChoice = -1;
        while (categoryChoice < 1 || categoryChoice > categories.length) {
            System.out.println("Select Donation Category:");
            for (int i = 0; i < categories.length; i++) {
                System.out.println((i + 1) + ". " + categories[i]);
            }
            System.out.print("Enter an option (1-4): ");
            if (scanner.hasNextInt()) {
                categoryChoice = scanner.nextInt();
                scanner.nextLine();
                if (categoryChoice < 1 || categoryChoice > categories.length) {
                    System.out.println("Invalid choice. Please select a number between 1 and " + categories.length + ".");
                }
            } else {
                System.out.println("Invalid input. Please enter a number.");
                scanner.next();
            }
        }
        return categories[categoryChoice - 1];
    }

    private String selectItemName(String category) {
        String[] clothingNames = {"Polo Tshirt", "Dress", "Hoodies", "Jacket"};
        String[] foodNames = {"Rice", "Bread", "Oatmeal", "Cookies"};
        String[] stationeryNames = {"Notebook", "Color Pen", "Pencil", "Story Book"};
        String[] selectedItems = null;

        // Normalize the category input (optional)
        category = category.trim().toLowerCase();

        // Initialize the selectedItems array based on the category
        if (category.equalsIgnoreCase("clothing")) {
            selectedItems = clothingNames;
        } else if (category.equalsIgnoreCase("food")) {
            selectedItems = foodNames;
        } else if (category.equalsIgnoreCase("stationery")) {  // Ensure spelling is correct here
            selectedItems = stationeryNames;
        }

        // Check if selectedItems is still null (i.e., invalid category)
        if (selectedItems == null) {
            System.out.println("Invalid category: " + category);
            return null; // or you can throw an exception
        }

        // Allow the user to select an item from the initialized array
        int itemNameChoice = -1;
        while (itemNameChoice < 1 || itemNameChoice > selectedItems.length) {
            System.out.println("Select Item Name:");
            for (int i = 0; i < selectedItems.length; i++) {
                System.out.println((i + 1) + ". " + selectedItems[i]);
            }
            System.out.print("Enter an option (1-" + selectedItems.length + "): ");
            if (scanner.hasNextInt()) {
                itemNameChoice = scanner.nextInt();
                scanner.nextLine(); // Consume newline
                if (itemNameChoice < 1 || itemNameChoice > selectedItems.length) {
                    System.out.println("Invalid choice. Please select a number between 1 and " + selectedItems.length + ".");
                }
            } else {
                System.out.println("Invalid input. Please enter a number.");
                scanner.next(); // Clear invalid input
            }
        }

        return selectedItems[itemNameChoice - 1]; // Return the selected item
    }

    private boolean askToContinue() {
        while (true) {
            System.out.print("Do you want to add another donation? (yes/no): ");
            String response = scanner.nextLine().trim().toLowerCase();

            if (response.equals("yes")) {
                return true;
            } else if (response.equals("no")) {
                return false;
            } else {
                System.out.println("Invalid input. Please enter 'yes' or 'no'.");
            }
        }
    }

    private String getValidQuantity() {
        String quantity;
        while (true) {
            System.out.print("Enter quantity: ");
            if (scanner.hasNextInt()) {
                quantity = String.valueOf(scanner.nextInt());
                scanner.nextLine();
                break;
            } else {
                System.out.println("Invalid input. Please enter a numeric value.");
                scanner.next();
            }
        }
        return quantity;
    }

    public Donation[] getDonationsByDonor(String donorID) {
        return donationControl.listDonationsByDonor(donorID);
    }

    private void removeDonation() {
        System.out.println("\n==========================================================================");
        System.out.println("                                Remove Donation                            ");
        System.out.println("==========================================================================");
        System.out.print("Enter donation ID to remove: ");
        String donationID = scanner.nextLine();

        boolean success = donorController.removeDonationFromDonor(donationID);
        if (success) {
            donationControl.removeDonation(donationID);
            System.out.println("Donation removed successfully.");
        } else {
            System.out.println("Failed to remove the donation.");
        }
    }

    private void searchDonation() {
        System.out.println("\n==========================================================================");
        System.out.println("                                Search Donation                            ");
        System.out.println("==========================================================================");
        System.out.print("Enter donation ID to search: ");
        String donationID = scanner.nextLine();
        Donation donation = donationControl.searchDonation(donationID);
        if (donation != null) {
            displayDonationDetails(donation);
        } else {
            System.out.println("No donation found for ID: " + donationID);
        }
    }

    private void displayDonationDetails(Donation donation) {
        System.out.printf("%-15s %-25s %-20s %-10s %n", "Donation ID", "Item Name", "Category", "Quantity");
        System.out.println("--------------  ------------------------  -------------------  ---------\n" + donation);
        ClearScreen.clearScreen();
    }

    // Method to amend a donation
    private void amendDonation() {
        System.out.println("\n==========================================================================");
        System.out.println("                                Amend Donation                            ");
        System.out.println("==========================================================================");

        System.out.println("These are the donations that are available for amendment:");
        donationControl.listAllDonations(false);

        System.out.print("Enter the Donation ID to amend: ");
        String donationID = scanner.nextLine();

        Donation existingDonation = donationControl.searchDonation(donationID);

        if (existingDonation == null) {
            System.out.println("Donation not found. Please check the Donation ID and try again.");
            return;
        }

        Donor existingDonor = existingDonation.getDonor();

        Donation updatedDonation = new Donation(
                existingDonation.getDonationID(),
                existingDonation.getItemName(),
                existingDonation.getCategory(),
                existingDonation.getQuantity(),
                existingDonor
        );

        boolean hasAmended = false;
        boolean keepAmending = true;

        while (keepAmending) {
            System.out.println("\n\nCurrent Donation Details:");
            System.out.printf("%-15s %-25s %-20s %-10s %n", "Donation ID", "Item Name", "Category", "Quantity");
            System.out.println("--------------  ------------------------  -------------------  ---------");
            System.out.println(updatedDonation);

            System.out.println("Select what you want to amend:");
            System.out.println("1. Category");
            System.out.println("2. Item Name");
            System.out.println("3. Quantity");
            System.out.println("4. Finish Amendments");
            System.out.print("Enter an option(1-4): ");

            int choice = getValidOption(1, 4);

            switch (choice) {
                case 1:
                    String newCategory = selectCategory();
                    updatedDonation.setCategory(newCategory);

                    if (newCategory.equals("Money")) {
                        updatedDonation.setItemName("Money");
                        System.out.print("New Quantity (Amount): ");
                        String newQuantity = getValidQuantity();
                        updatedDonation.setQuantity(newQuantity);
                    } else {
                        String newItemName = selectItemName(newCategory);
                        updatedDonation.setItemName(newItemName);
                    }
                    hasAmended = true;
                    break;

                case 2:
                    if (!updatedDonation.getCategory().equals("Money")) {
                        String newItemName = selectItemName(updatedDonation.getCategory());
                        updatedDonation.setItemName(newItemName);
                        hasAmended = true;
                    } else {
                        System.out.println("Item Name is set to 'Money' by default for the 'Money' category.");
                    }
                    break;

                case 3:
                    System.out.print("New Quantity (current: " + updatedDonation.getQuantity() + "): ");
                    String newQuantity = getValidQuantity();
                    updatedDonation.setQuantity(newQuantity);
                    hasAmended = true;
                    break;

                case 4:
                    keepAmending = false;
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }

            if (keepAmending) {
                keepAmending = askToContinueAmending();
            }
        }

        if (hasAmended) {
            donationControl.amendDonation(donationID, updatedDonation);
            for (Donor donor : donorController.getAllDonors()) {
                donor.updateDonation(existingDonation, updatedDonation);
            }
        }
    }

    private boolean askToContinueAmending() {
        while (true) {
            System.out.print("Do you want to amend another part of this donation? (yes/no): ");
            String response = scanner.nextLine().trim().toLowerCase();

            if (response.equals("yes")) {
                return true;
            } else if (response.equals("no")) {
                return false;
            } else {
                System.out.println("Invalid input. Please enter 'yes' or 'no'.");
            }
        }
    }

    private int getValidOption(int min, int max) {
        int option;
        while (true) {
            if (scanner.hasNextInt()) {
                option = scanner.nextInt();
                scanner.nextLine();
                if (option >= min && option <= max) {
                    return option;
                } else {
                    System.out.println("Invalid option. Please enter a number between " + min + " and " + max + ".");
                }
            } else {
                System.out.println("Invalid input. Please enter a number between " + min + " and " + max + ".");
                scanner.next();
            }
        }
    }

    private void listDonationsByDonor() {
        System.out.print("Enter Donor ID to list donations: ");
        String donorID = scanner.nextLine();

        Donation[] donationsByDonor = donationControl.listDonationsByDonor(donorID);

        if (donationsByDonor.length == 0) {
            System.out.println("No donations found for donor: " + donorID);
            return;
        }
        Donor donor = donationsByDonor[0].getDonor();
        System.out.println("\n==========================================================================");
        System.out.println("                         Donations List for Donor                         ");
        System.out.println("==========================================================================");
        System.out.printf("Donor ID: %-10s   Donor Name: %-20s%n", donor.getDonorID(), donor.getName());
        System.out.println("===========================================");

        // Table heading
        System.out.printf("%-15s %-25s %-20s %-10s%n", "Donation ID", "Item Name", "Category", "Quantity");
        System.out.println("--------------  ------------------------  -------------------  ----------");

        for (Donation donation : donationsByDonor) {
            System.out.printf("%-15s %-25s %-20s %-10s %n",
                    donation.getDonationID(),
                    donation.getItemName(),
                    donation.getCategory(),
                    donation.getQuantity());

        }
    }

    private void filterDonations() {
        System.out.println("\n==========================================================================");
        System.out.println("                                Filter Donation                            ");
        System.out.println("==========================================================================");

        String[] categories = {"Clothing", "Food", "Stationery", "Money"};
        String[] clothingItems = {"Polo Tshirt", "Dress", "Hoodies", "Jacket"};
        String[] foodItems = {"Rice", "Bread", "Oatmeal", "Cookies"};
        String[] stationeryItems = {"Notebook", "Color Pen", "Pencil", "Story Book"};

        System.out.println("Select a category:");
        System.out.println("1. Clothing\n2. Food\n3. Stationery\n4. Money\n5. Skip");
        System.out.print("Enter an option (1-5): ");
        int categoryOption = getValidOption(1, 5);

        String category = null;
        String itemName = null;

        if (categoryOption != 5) {
            category = categories[categoryOption - 1];

            if (!category.equals("Money")) {
                String[] items = null;
                if (category.equals("Clothing")) {
                    items = clothingItems;
                } else if (category.equals("Food")) {
                    items = foodItems;
                } else if (category.equals("Stationery")) {
                    items = stationeryItems;
                }

                System.out.println("Select an item:");
                for (int i = 0; i < items.length; i++) {
                    System.out.println((i + 1) + ". " + items[i]);
                }
                System.out.println((items.length + 1) + ". Skip");
                System.out.print("Enter an option (1-" + (items.length + 1) + "): ");
                int itemOption = getValidOption(1, items.length + 1);

                if (itemOption != items.length + 1) {
                    itemName = items[itemOption - 1];
                }
            } else {
                itemName = "Money";
            }
        } else {
            System.out.println("You skipped category selection. Please choose an item.");
            itemName = promptForItemSelection();
        }

        donationControl.filterDonations(category, itemName);
    }

    private String promptForItemSelection() {
        String[] allItems = {"Polo Tshirt", "Dress", "Hoodies", "Jacket",
            "Rice", "Bread", "Oatmeal", "Cookies",
            "Notebook", "Color Pen", "Pencil", "Story Book",
            "Money"};

        System.out.println("Please select an item from the list below:");
        for (int i = 0; i < allItems.length; i++) {
            System.out.println((i + 1) + ". " + allItems[i]);
        }
        System.out.println((allItems.length + 1) + ". Skip");
        System.out.print("Enter an option (1-" + (allItems.length + 1) + "): ");

        int itemOption = getValidOption(1, allItems.length + 1);

        if (itemOption == allItems.length + 1) {
            return null;
        }

        return allItems[itemOption - 1];
    }


}
