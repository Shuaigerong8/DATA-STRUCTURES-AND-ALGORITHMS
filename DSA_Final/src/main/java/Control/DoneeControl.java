/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Control;

import Entity.Donee;
import Entity.Donation;
import ADT.ArrayStack;
import java.util.Scanner;
import Boundary.DonationManagementUI;
import Boundary.DonorManagementUI;
import java.time.LocalDateTime;
import java.util.Date;

/**
 *
 * @author USER
 */
public class DoneeControl {
    private ArrayStack<Donee> doneeStack;
    private DonationControl donation;
    Scanner input=new Scanner(System.in);
    
    public DoneeControl() {
        this.doneeStack = new ArrayStack<>();
    }
    
    //set some donee in the stack
    public void Setdonee(){
        Donee donee1 = new Donee("N2451", "John Doe", "0123456789", "individual", 1200.00, "123 Street");
        Donee donee2 = new Donee("N8372", "Alice Smith", "0987654321", "organization", 5000.00, "456 Avenue");
        Donee donee3 = new Donee("N4783", "Bob Johnson", "5678101234", "organization", 1000.00, "789 Boulevard");
        Donee donee4 = new Donee("N2383", "John", "0123456749", "individual", 1500.00, "123 Street");
        Donee donee5 = new Donee("N2093", "Smith", "0987654321", "individual", 2000.00, "456 Avenue");
        Donee donee6 = new Donee("N1233", "Bob", "5678901234", "organization", 800.00, "789 Boulevard");
        Donee donee7 = new Donee("N3423", "Doe", "0123476789", "individual", 1200.00, "123 Street");
        Donee donee8 = new Donee("N2313", "Alice", "0987604321", "organization", 500.00, "456 Avenue");
        Donee donee9 = new Donee("N6543", "Johnson", "5678903234", "organization", 850.00, "789 Boulevard");
        Donee donee10 = new Donee("N2413", "Alice Koh", "0987623321", "family", 15000.00, "456 Avenue");
        Donee donee11 = new Donee("N6343", "Johnson Teoh", "5678953234", "family", 1850.00, "789 Boulevard");
        Donee donee12 = new Donee("N6503", "Johnson Tan", "5678673234", "family", 800.00, "789 Boulevard");
        doneeStack.push(donee1);
        doneeStack.push(donee2);
        doneeStack.push(donee3);
        doneeStack.push(donee4);
        doneeStack.push(donee5);
        doneeStack.push(donee6);
        doneeStack.push(donee7);
        doneeStack.push(donee8);
        doneeStack.push(donee9);
        doneeStack.push(donee10);
        doneeStack.push(donee11);
        doneeStack.push(donee12);
    }
    // Add a new donee
    public void addDonee(Donee donee) {

        doneeStack.push(donee);
    }

    public void updateDonation(Donee donee, Donation updatedDonation) {
    ArrayStack<Donation> tempStack = new ArrayStack<>(); // Temporary stack to hold donations
    boolean donationFound = false;

    // Retrieve the donations stack from the donee
    ArrayStack<Donation> donations = donee.getDonations();

    // Search through the stack for the donation by donationId
    while (!donations.isEmpty()) {
        Donation currentDonation = donations.pop(); // Pop the top donation

        // Check if this is the donation to update
        if (currentDonation.getDonationID().equals(updatedDonation.getDonationID())) {
            // Update the donation by pushing the updatedDonation into the tempStack
            tempStack.push(updatedDonation);
            donationFound = true; // Mark that the donation has been found and updated
        } else {
            // Push the current donation to the temp stack if it's not the one we are updating
            tempStack.push(currentDonation);
        }
    }

    // After processing, move all elements back from the temp stack to the original stack
    while (!tempStack.isEmpty()) {
        donations.push(tempStack.pop());
    }

    // If the donation was not found, print an error message
    if (!donationFound) {
        System.out.println("Donation with ID " + updatedDonation.getDonationID() + " not found.");
    } else {
        System.out.println("Donation with ID " + updatedDonation.getDonationID() + " successfully updated.");
    }
}


    
    // Remove a donee by id from the middle of the stack
    public Donee removeDonee(String id) {
        ArrayStack<Donee> tempStack = new ArrayStack<>(); // Temporary stack to hold donees
        Donee removedDonee = null;

        // Search for the donee with the given id
        while (!doneeStack.isEmpty()) {
            Donee currentDonee = doneeStack.pop();
            if (currentDonee.getId().equals(id)) {
                removedDonee = currentDonee; // Donee found, mark for removal
                break;
            } else {
                tempStack.push(currentDonee); // Push other donees to tempStack
            }
        }

        // Restore the original stack order
        while (!tempStack.isEmpty()) {
            doneeStack.push(tempStack.pop());
        }

        if (removedDonee == null) {
            System.out.println("Donee with ID: " + id + " not found.");
        } else {
            System.out.println("Donee with ID: " + id + " has been removed.");
        }

        return removedDonee;
    }

    


    
    public void updateDonee(String id, String name, String phoneNo, String type, double monthlyIncome, String address) {
        ArrayStack<Donee> tempStack = new ArrayStack<>();
        Donee updatedDonee = null;

        
        while (!doneeStack.isEmpty()) {
            Donee currentDonee = doneeStack.pop();
            if (id.equals(currentDonee.getId())) {
                
                currentDonee.setName(name);
                currentDonee.setPhoneNo(phoneNo);
                currentDonee.setType(type);
                currentDonee.setMonthlyIncome(monthlyIncome);
                currentDonee.setAddress(address);
                updatedDonee = currentDonee;
            }
            tempStack.push(currentDonee);
        }

        
        while (!tempStack.isEmpty()) {
            doneeStack.push(tempStack.pop());
        }

        
        if (updatedDonee == null) {
            System.out.println("Donee with ID: " + id + " not found.");
        } else {
            System.out.println("Donee with ID: " + id + " updated successfully.");
        }
    }

    
    public void updateDonee() {
        String updateId;
        Donee foundDonee;

        System.out.print("Enter Donee ID to update: ");
        updateId = input.nextLine();

        
        foundDonee = searchDonee(updateId);

        if (foundDonee != null) {
            System.out.println("Donee found. Proceeding with update.");

            boolean continueUpdating = true;
            while (continueUpdating) {
                System.out.println("\nChoose the information to update:");
                System.out.println("1. Name");
                System.out.println("2. Phone Number");
                System.out.println("3. Type");
                System.out.println("4. Monthly Income");
                System.out.println("5. Address");
                System.out.println("6. Update All");
                System.out.println("7. Exit");

                System.out.print("Enter your choice: ");
                int choice = input.nextInt();
                input.nextLine(); // consume newline left by nextInt()

                switch (choice) {
                    case 1:
                        foundDonee.setName(updateName());
                        break;
                    case 2:
                        foundDonee.setPhoneNo(updatePhoneNo());
                        break;
                    case 3:
                        foundDonee.setType(updateType());
                        break;
                    case 4:
                        foundDonee.setMonthlyIncome(updateMonthlyIncome());
                        break;
                    case 5:
                        foundDonee.setAddress(updateAddress());
                        break;
                    case 6:
                        foundDonee.setName(updateName());
                        foundDonee.setPhoneNo(updatePhoneNo());
                        foundDonee.setType(updateType());
                        foundDonee.setMonthlyIncome(updateMonthlyIncome());
                        foundDonee.setAddress(updateAddress());
                        break;
                    case 7:
                        continueUpdating = false;
                        break;
                    default:
                        System.out.println("Invalid choice. Please try again.");
                        break;
                }

                if (choice == 6 || choice < 7) {
                    System.out.println("Update complete.");
                }
            }
            
            updateDonee(
                foundDonee.getId(),
                foundDonee.getName(),
                foundDonee.getPhoneNo(),
                foundDonee.getType(),
                foundDonee.getMonthlyIncome(),
                foundDonee.getAddress()
            );
        } else {
            System.out.println("Donee with ID " + updateId + " not found. Please try again.");
        }
    }

    
    private String updateName() {
        String updateName = null;
        int x;
        do {
            try {
                System.out.print("Enter Donee Name: ");
                updateName = input.nextLine();
                x = 0;
                if (updateName.length() < 5 || !updateName.matches("^[a-zA-Z ]+$")) {
                    throw new IllegalArgumentException("Name must be at least 5 characters long.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
                x = 1;
            }
        } while (x == 1);
        return updateName;
    }

    
    private String updatePhoneNo() {
        String updatePhoneNo;
        int x;
        do {
            System.out.print("Enter Donee Phone Number: ");
            updatePhoneNo = input.nextLine();
            try {
                if (updatePhoneNo.length() == 10 && updatePhoneNo.matches("\\d+")) {
                    x = 0;
                } else {
                    throw new IllegalArgumentException("Invalid phone number format (must be 10 digits).");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
                x = 1;
            }
        } while (x == 1);
        return updatePhoneNo;
    }

    
    private String updateType() {
        String updateType;
        int x;
        do {
            System.out.print("Enter Donee Type (Individual / Organization / Family): ");
            updateType = input.nextLine().toLowerCase();
            switch (updateType) {
                case "individual":
                case "organization":
                case "family":
                    x = 0;
                    break;
                default:
                    System.out.println("Invalid type. Please enter 'Individual' / 'Organization' / 'Family':");
                    x = 1;
                    break;
            }
        } while (x == 1);
        return updateType;
    }

    
    private double updateMonthlyIncome() {
        double updateMonthlyIncome = 0.0;
        int x;
        do {
            System.out.print("Enter Donee Monthly Income: ");
            String incomeInput = input.nextLine();
            if (incomeInput.matches("\\d+\\.\\d{2}")) {
                updateMonthlyIncome = Double.parseDouble(incomeInput);
                x = 0;
            } else {
                System.out.println("Invalid input. Please enter a valid number with exactly two decimal places:");
                x = 1;
            }
        } while (x == 1);
        return updateMonthlyIncome;
    }

   
    private String updateAddress() {
        String updateAddress;
        int x;
        do {
            System.out.print("Enter Donee Address (minimum 10 characters): ");
            updateAddress = input.nextLine();
            if (updateAddress.length() >= 10) {
                x = 0;
            } else {
                System.out.println("Address must be at least 10 characters long.");
                x = 1;
            }
        } while (x == 1);
        return updateAddress;
    }

    




   
    public Donee searchDonee(String id) {
        ArrayStack<Donee> tempStack = new ArrayStack<>();
        Donee foundDonee = null;

        while (!doneeStack.isEmpty()) {
            Donee currentDonee = doneeStack.pop();
            if (id.equals(currentDonee.getId())) {
                foundDonee = currentDonee;
            }
            tempStack.push(currentDonee);
        }

        while (!tempStack.isEmpty()) {
            doneeStack.push(tempStack.pop());
        }

        if (foundDonee == null) {
            System.out.println("Donee with ID: " + id + " not found.");
        }

        return foundDonee;
    }

    // List donees with all donations made
 public void listDonees() {
    ArrayStack<Donee> tempStack = new ArrayStack<>();

    
    System.out.println("LIST ALL DONEE:");
    System.out.println("--------------  ------------------------  -------------------  -------------------  ------------");
    System.out.printf("%-15s %-25s %-20s %-20s %-12s %n", "Donee ID", "Name", "Phone No", "Type", "DonationID");
    System.out.println("--------------  ------------------------  -------------------  -------------------  ------------");

    while (!doneeStack.isEmpty()) {
        Donee donee = doneeStack.pop();
        
        System.out.println(donee);
        tempStack.push(donee);
    }

    
    while (!tempStack.isEmpty()) {
        doneeStack.push(tempStack.pop());
    }
}


    // Filter donees based on criteria (e.g., type)
    public ArrayStack<Donee> filterDonees(String type) {
        ArrayStack<Donee> filteredDonees = new ArrayStack<>();
        ArrayStack<Donee> tempStack = new ArrayStack<>();

        while (!doneeStack.isEmpty()) {
            Donee donee = doneeStack.pop();
            if (donee.getType().equalsIgnoreCase(type)) {
                filteredDonees.push(donee);
            }
            tempStack.push(donee);
        }

        while (!tempStack.isEmpty()) {
            doneeStack.push(tempStack.pop());
        }

        return filteredDonees;
    }

    // Generate summary reports
public void generateSummaryReportone() {
    ArrayStack<Donee> tempStack = new ArrayStack<>(); 
    int totalDonees = 0;  
    int totalDonations = 0;  
Date currentDate = new Date();
    System.out.println("-----------------------------------------------------------------------------------------------------");
    System.out.println("                                Donee Donation Report                   "+currentDate);
    System.out.println("-----------------------------------------------------------------------------------------------------");
    System.out.printf("%-15s %-25s %-20s %-20s %-10s\n", "Donee ID", "Donee Name", "Phone No", "Type", "Donations Count");
    System.out.println("--------------  ------------------------  -------------------  -------------------  -----------------");

    
    while (!doneeStack.isEmpty()) {
        Donee donee = doneeStack.pop();  
        totalDonees++;  

        
        ArrayStack<Donation> donationStack = new ArrayStack<>();
        int donationCount = 0;  

        while (!donee.getDonations().isEmpty()) {
            Donation donation = donee.getDonations().pop();
            donationCount++;  
            donationStack.push(donation);  
        }

        
        while (!donationStack.isEmpty()) {
            donee.getDonations().push(donationStack.pop());
        }

        totalDonations += donationCount;  

        
        System.out.printf("%-15s %-25s %-20s %-20s %-10d\n", 
                donee.getId(), donee.getName(), donee.getPhoneNo(), donee.getType(), donationCount);

        
        tempStack.push(donee);
    }

    
    while (!tempStack.isEmpty()) {
        doneeStack.push(tempStack.pop());
    }

    
    System.out.println("-----------------------------------------------------------------------------------------------------");
    System.out.println("Total Donees:     " + totalDonees);
    System.out.println("Total Donations:  " + totalDonations);
}


public void generateSummaryReportTwo() {
    ArrayStack<Donee> tempStack = new ArrayStack<>();
    ArrayStack<Donee> categoryA = new ArrayStack<>();
    ArrayStack<Donee> categoryB = new ArrayStack<>();
    ArrayStack<Donee> categoryC = new ArrayStack<>();
Date currentDate = new Date();

    int totalA = 0, totalAInd = 0, totalAFam = 0, totalAOrg = 0;
    int totalB = 0, totalBInd = 0, totalBFam = 0, totalBOrg = 0;
    int totalC = 0, totalCInd = 0, totalCFam = 0, totalCOrg = 0;

    // Traverse Donee stack and categorize based on income and type
    while (!doneeStack.isEmpty()) {
        Donee donee = doneeStack.pop();
        double income = donee.getMonthlyIncome();
        String type = donee.getType().toLowerCase();

        // Categorize Donee into A, B, or C
        if (type.equals("individual")) {
            if (income < 500) {
                categoryA.push(donee);
                totalA++;
                totalAInd++;
            } else if (income >= 500 && income <= 1000) {
                categoryB.push(donee);
                totalB++;
                totalBInd++;
            } else if (income > 1000) {
                categoryC.push(donee);
                totalC++;
                totalCInd++;
            }
        } else if (type.equals("family")) {
            if (income < 800) {
                categoryA.push(donee);
                totalA++;
                totalAFam++;
            } else if (income >= 800 && income <= 1500) {
                categoryB.push(donee);
                totalB++;
                totalBFam++;
            } else if (income > 1500) {
                categoryC.push(donee);
                totalC++;
                totalCFam++;
            }
        } else if (type.equals("organization")) {
            if (income < 1000) {
                categoryA.push(donee);
                totalA++;
                totalAOrg++;
            } else if (income >= 1000 && income <= 2000) {
                categoryB.push(donee);
                totalB++;
                totalBOrg++;
            } else if (income > 2000) {
                categoryC.push(donee);
                totalC++;
                totalCOrg++;
            }
        }

        // Push Donee to tempStack to restore doneeStack later
        tempStack.push(donee);
    }

    
    while (!tempStack.isEmpty()) {
        doneeStack.push(tempStack.pop());
    }
    // Print categorized report
    System.out.println("Category A Report (Individual < RM500 , Family < RM800 , Organization < RM1000)");
    System.out.println("------------------------------------------------------------------------------------------------");
    System.out.println("                                    CATEGORY A                      "+currentDate);
    System.out.println("------------------------------------------------------------------------------------------------");
    printDoneeReport(categoryA);
    System.out.println("------------------------------------------------------------------------------------------------");
    System.out.println("Total Donees in Category A: " + totalA);
    System.out.println("  - Individuals: " + totalAInd);
    System.out.println("  - Families: " + totalAFam);
    System.out.println("  - Organizations: " + totalAOrg);
    System.out.println("\nCategory B Report (RM500 <= Individual <= RM1000 , RM800 <= Family <= RM1500 , RM1000 <= Organization <= RM2000)");
    System.out.println("------------------------------------------------------------------------------------------------");
    System.out.println("                                    CATEGORY B                     "+currentDate);
    System.out.println("------------------------------------------------------------------------------------------------");
    printDoneeReport(categoryB);
    System.out.println("------------------------------------------------------------------------------------------------");
    System.out.println("Total Donees in Category B: " + totalB);
    System.out.println("  - Individuals: " + totalBInd);
    System.out.println("  - Families: " + totalBFam);
    System.out.println("  - Organizations: " + totalBOrg);
    System.out.println("\nCategory C Report (RM1000 > Individual , RM1500 > Family , RM2000 > Organization )");
    System.out.println("------------------------------------------------------------------------------------------------");
    System.out.println("                                    CATEGORY C                     "+currentDate);
    System.out.println("------------------------------------------------------------------------------------------------");
    printDoneeReport(categoryC);
    System.out.println("------------------------------------------------------------------------------------------------");
    System.out.println("Total Donees in Category C: " + totalC);
    System.out.println("  - Individuals: " + totalCInd);
    System.out.println("  - Families: " + totalCFam);
    System.out.println("  - Organizations: " + totalCOrg);
}



private void printDoneeReport(ArrayStack<Donee> stack) {
    ArrayStack<Donee> tempStack = new ArrayStack<>();

    System.out.printf("%-15s %-25s %-20s %-20s %-12s %n", "Donee ID", "Name", "Phone No", "Type", "Income");
    System.out.println("--------------  ------------------------  -------------------  -------------------  ------------");

    while (!stack.isEmpty()) {
        Donee donee = stack.pop();
        System.out.printf("%-15s %-25s %-20s %-20s %12.2f %n", donee.getId(), donee.getName(), donee.getPhoneNo(),donee.getType(), donee.getMonthlyIncome());
        tempStack.push(donee);
    }

   
    while (!tempStack.isEmpty()) {
        stack.push(tempStack.pop());
    }
}

}
    






     
    
    
    
    
   