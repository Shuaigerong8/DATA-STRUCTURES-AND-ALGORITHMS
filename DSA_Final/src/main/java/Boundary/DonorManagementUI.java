/**
 *
 * @author Lee Xiao Syuen
 */
package Boundary;

import Control.DonationControl;
import Control.DonorController;
import Entity.Donor;
import Control.GenerateReport;
import java.util.Scanner;
import utility.ClearScreen;

public class DonorManagementUI {
    
    private DonorController controller;
    private DonationManagementUI donationUI;
    private DonationControl donationControl;
    private final GenerateReport generateReport;
    private Scanner scanner;
    
    public DonorManagementUI(DonorController controller, DonationManagementUI donationUI, DonationControl donationControl, GenerateReport generateReport) {
        this.controller = controller;
        this.donationUI = donationUI;
        this.donationControl = donationControl;
        this.generateReport = generateReport;
        this.scanner = new Scanner(System.in);
    }
    
    public void start() {
        int choice;
        ClearScreen.clearScreen();
        
        do {
            System.out.println("==========================================================================");
            System.out.println("                          Donor Management System                         ");
            System.out.println("==========================================================================");
            System.out.println("1. Add Donor");
            System.out.println("2. Update Donor");
            System.out.println("3. Remove Donor");
            System.out.println("4. List All Donors");
            System.out.println("5. Search Donor");
            System.out.println("6. Filter Donors");
            System.out.println("7. Categorize Donors by Type");
            System.out.println("8. List All Donations by Donor");
            System.out.println("9. Generate Donor Summary Report");
            System.out.println("10.Generate Top 3 Donors Report");
            System.out.println("11. Exit");
            
            while (true) {
                System.out.print("Enter your choice (1-11): ");
                if (scanner.hasNextInt()) {
                    choice = scanner.nextInt();
                    scanner.nextLine(); // Consume the newline
                    if (choice >= 1 && choice <= 11) {
                        break;
                    } else {
                        System.out.println("Invalid choice. Please enter a number between 1 and 11.");
                    }
                } else {
                    System.out.println("Invalid input. Please enter a number between 1 and 11.");
                    scanner.next(); // Consume invalid input
                }
            }
            
            switch (choice) {
                case 1 ->
                    addDonor();
                case 2 ->
                    updateDonor();
                case 3 ->
                    removeDonor();
                case 4 ->
                    listAllDonors();
                case 5 ->
                    searchDonor();
                case 6 ->
                    filterDonors();
                case 7 ->
                    categorizeDonorsByType();
                case 8 ->
                    listDonorsWithAllDonations();
                case 9 ->
                    generateReport.generateDonorSummary();
                case 10 ->
                    generateReport.generateTop3DonorsReport();
                case 11 -> {
                    System.out.println("Returning to Main Menu...");
                    ClearScreen.clearScreen();
                    return;
                }
            }
        } while (choice != 11);
        
        scanner.close();
    }
    
    private void addDonor() {
        ClearScreen.clearScreen();
        
        System.out.println("==========================================================================");
        System.out.println("                            Add Donor Information                         ");
        System.out.println("==========================================================================");

        // Prompt for inputs with validation in real-time
        String name = promptForValidName();
        String gender = promptForValidGender();
        String type = promptForValidType();
        String category = promptForValidCategory();
        String address = inputString("Enter Address: ");
        String email = promptForValidEmail();
        String phoneNumber = promptForValidPhoneNumber();
        
        Donor donor = new Donor(controller.getDonorID(), name, gender, type, category, address, email, phoneNumber);
        controller.addDonor(donor);
        System.out.println("Donor added successfully. Donor ID: " + donor.getDonorID());
        
        donationControl.addDonorToDonation(donor);
        // Optionally prompt for donations
        donationUI.addDonation(donor.getDonorID());
        ClearScreen.clearScreen();
    }
    
    private void updateDonor() {
        ClearScreen.clearScreen();
        
        System.out.println("==========================================================================");
        System.out.println("                         Update Donor Information                         ");
        System.out.println("==========================================================================");
        
        boolean donorFound = false;
        
        while (!donorFound) {
            System.out.print("Enter Donor ID to update: ");
            String donorID = scanner.nextLine().trim();
            
            Donor existingDonor = controller.searchDonor(donorID);
            if (existingDonor == null) {
                System.out.println("Donor not found.");
                if (!askToTryAgain()) {
                    return; // Return to the main menu
                }
            } else {
                donorFound = true;

                // Display the current donor information
                System.out.println("\nCurrent Donor Information:");
                System.out.println("Donor ID: " + existingDonor.getDonorID());
                System.out.println("Name: " + existingDonor.getName());
                System.out.println("Gender: " + existingDonor.getGender());
                System.out.println("Type: " + existingDonor.getType());
                System.out.println("Category: " + existingDonor.getCategory());
                System.out.println("Address: " + existingDonor.getAddress());
                System.out.println("Email: " + existingDonor.getEmail());
                System.out.println("Phone Number: " + existingDonor.getPhoneNumber());
                System.out.println();

                // Update donor details
                String newName = existingDonor.getName();
                String newGender = existingDonor.getGender();
                String newType = existingDonor.getType();
                String newCategory = existingDonor.getCategory();
                String newAddress = existingDonor.getAddress();
                String newEmail = existingDonor.getEmail();
                String newPhoneNumber = existingDonor.getPhoneNumber();
                
                boolean updating = true;
                while (updating) {
                    System.out.println("\nSelect information to update:");
                    System.out.println("1. Name");
                    System.out.println("2. Gender");
                    System.out.println("3. Type");
                    System.out.println("4. Category");
                    System.out.println("5. Address");
                    System.out.println("6. Email");
                    System.out.println("7. Phone Number");
                    System.out.println("8. Finish updating");
                    System.out.print("Enter your choice (1-8): ");
                    
                    int choice = scanner.nextInt();
                    scanner.nextLine(); // Consume the newline

                    switch (choice) {
                        case 1 ->
                            newName = promptForValidName();
                        case 2 ->
                            newGender = promptForValidGender();
                        case 3 ->
                            newType = promptForValidType();
                        case 4 ->
                            newCategory = promptForValidCategory();
                        case 5 ->
                            newAddress = inputString("Enter new Address (leave blank to keep current): ");
                        case 6 ->
                            newEmail = promptForValidEmail();
                        case 7 ->
                            newPhoneNumber = promptForValidPhoneNumber();
                        case 8 ->
                            updating = false;
                        default ->
                            System.out.println("Invalid choice. Please choose a valid option.");
                    }
                }
                
                controller.updateDonor(donorID, newName, newGender, newType, newCategory, newAddress, newEmail, newPhoneNumber);
                System.out.println("Donor information updated successfully.");
            }
        }
        ClearScreen.clearScreen();
    }
    
    private void removeDonor() {
        ClearScreen.clearScreen();
        
        System.out.println("==========================================================================");
        System.out.println("                               Remove Donor                               ");
        System.out.println("==========================================================================");
        
        boolean donorFound = false;
        
        while (!donorFound) {
            System.out.print("Enter Donor ID to remove: ");
            String donorID = scanner.nextLine().trim();
            
            donationControl.removeDonor(donorID);
            boolean removed = controller.removeDonor(donorID);
            if (!removed) {
                System.out.println("Donor not found.");
                if (!askToTryAgain()) {
                    return; // Return to the main menu
                }
            } else {
                donorFound = true;
                System.out.println("Donor removed successfully.");
            }
        }
        ClearScreen.clearScreen();
        
    }
    
    private void searchDonor() {
        ClearScreen.clearScreen();
        
        System.out.println("==========================================================================");
        System.out.println("                         Search Donor Information                         ");
        System.out.println("==========================================================================");
        
        boolean donorFound = false;
        
        while (!donorFound) {
            System.out.print("Enter Donor ID to search: ");
            String donorID = scanner.nextLine().trim();
            
            Donor donor = controller.searchDonor(donorID);
            if (donor != null) {
                donorFound = true;
                System.out.println("\nDonor Information:");
                System.out.printf("%-15s: %s%n", "Donor ID", donor.getDonorID());
                System.out.printf("%-15s: %s%n", "Name", donor.getName());
                System.out.printf("%-15s: %s%n", "Gender", donor.getGender());
                System.out.printf("%-15s: %s%n", "Type", donor.getType());
                System.out.printf("%-15s: %s%n", "Category", donor.getCategory());
                System.out.printf("%-15s: %s%n", "Address", donor.getAddress());
                System.out.printf("%-15s: %s%n", "Email", donor.getEmail());
                System.out.printf("%-15s: %s%n", "Phone Number", donor.getPhoneNumber());
            } else {
                System.out.println("Donor not found.");
                if (!askToTryAgain()) {
                    return; // Return to the main menu
                }
            }
        }
        ClearScreen.clearScreen();
    }
    
    private void listAllDonors() {
        ClearScreen.clearScreen();
        System.out.println("==========================================================================");
        System.out.println("                            List of All Donors                            ");
        System.out.println("==========================================================================");
        controller.listAllDonors();
        ClearScreen.clearScreen();
    }
    
    private void filterDonors() {
        ClearScreen.clearScreen();
        System.out.println("==========================================================================");
        System.out.println("                               Filter Donor                               ");
        System.out.println("==========================================================================");
        
        System.out.println("************NOTE: LEAVE BLANK FOR NO FILTER************\n ");
        String type = inputString("Enter Donor Type (government/private/public): ");
        String category = inputString("Enter Donor Category (organization/individual): ");
        String gender = inputString("Enter Gender (f/m): ");
        
        controller.filterDonors(
                type.isEmpty() ? null : type,
                category.isEmpty() ? null : category,
                gender.isEmpty() ? null : gender
        );
        ClearScreen.clearScreen();
    }
    
    private void categorizeDonorsByType() {
        ClearScreen.clearScreen();
        
        System.out.println("==========================================================================");
        System.out.println("                          Categorize Donors by Type                       ");
        System.out.println("==========================================================================");

        // Show donors of type: Government
        System.out.println("Government Donors:");
        controller.listDonorsByType("government");

        // Show donors of type: Private
        System.out.println("\nPrivate Donors:");
        controller.listDonorsByType("private");

        // Show donors of type: Public
        System.out.println("\nPublic Donors:");
        controller.listDonorsByType("public");
        
        ClearScreen.clearScreen();
    }
    
    private void listDonorsWithAllDonations() {
        ClearScreen.clearScreen();
        System.out.println("==========================================================================");
        System.out.println("                       List All Donations By Donor                        ");
        System.out.println("==========================================================================");
        controller.listDonorsWithAllDonations();
        ClearScreen.clearScreen();
    }
    
    private String promptForValidName() {
        String name;
        do {
            System.out.print("Enter Donor Name: ");
            name = scanner.nextLine().trim();
            if (controller.isValidName(name)) {
                break;
            } else {
                System.out.println("Invalid name. Please try again.");
            }
        } while (true);
        return name;
    }
    
    private String promptForValidGender() {
        String gender;
        do {
            System.out.print("Enter Gender (f/m): ");
            gender = scanner.nextLine().trim();
            if (controller.isValidGender(gender)) {
                break;
            } else {
                System.out.println("Invalid gender. Please enter 'f' for female or 'm' for male.");
            }
        } while (true);
        return gender;
    }
    
    private String promptForValidType() {
        String type;
        do {
            System.out.print("Enter Donor Type (government/private/public): ");
            type = scanner.nextLine().trim();
            if (controller.isValidType(type)) {
                break;
            } else {
                System.out.println("Invalid type. Please enter 'government', 'private', or 'public'.");
            }
        } while (true);
        return type;
    }
    
    private String promptForValidCategory() {
        String category;
        do {
            System.out.print("Enter Donor Category (organization/individual): ");
            category = scanner.nextLine().trim();
            if (controller.isValidCategory(category)) {
                break;
            } else {
                System.out.println("Invalid category. Please enter 'organization' or 'individual'.");
            }
        } while (true);
        return category;
    }
    
    private String promptForValidEmail() {
        String email;
        do {
            System.out.print("Enter Email: ");
            email = scanner.nextLine().trim();
            if (controller.isValidEmail(email)) {
                break;
            } else {
                System.out.println("Invalid email format. Please enter a valid email.");
            }
        } while (true);
        return email;
    }
    
    private String promptForValidPhoneNumber() {
        String phoneNumber;
        do {
            System.out.print("Enter Phone Number: ");
            phoneNumber = scanner.nextLine().trim();
            if (controller.isValidPhoneNumber(phoneNumber)) {
                break;
            } else {
                System.out.println("Invalid phone number. Please enter a valid phone number.");
            }
        } while (true);
        return phoneNumber;
    }
    
    private String inputString(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }
    
    private boolean askToTryAgain() {
        while (true) {
            System.out.print("Do you want to try again? (yes/no): ");
            String response = scanner.nextLine().trim().toLowerCase();
            
            switch (response) {
                case "yes" -> {
                    return true; // Try again
                }
                case "no" -> {
                    System.out.println("Returning to the main menu...");
                    ClearScreen.clearScreen();
                    return false; // Return to the main menu
                }
                default ->
                    System.out.println("Invalid input. Please enter 'yes' or 'no'.");
            }
        }
    }
    
}
