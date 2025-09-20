/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Boundary;

import Control.DoneeControl;
import Entity.Donee;
import Entity.Donor;
import ADT.ListInterface;
import ADT.ArrayStack;
import ADT.StackInterface;
import Control.DonationControl;
import Control.DonorController;
import Entity.Donation;
import Entity.Donor;
import java.util.Iterator;
import java.util.Scanner;
import utility.ClearScreen;

/**
 *
 * @author roumin
 */
public class DoneeManagementUI {
    int x;
    private ArrayStack<Donee> donee;
    private DoneeControl doneecontrol;
    Scanner input = new Scanner(System.in);
    private DonationControl donationcontrol;
    private DonorController donorcontrol;
    private DonationManagementUI donationui;
    int option;
    Donee newdonee;
    ArrayStack<Donation> donation;
    ClearScreen clear=new ClearScreen();


    public DoneeManagementUI() {
         donation = new ArrayStack<>(); // Initialize the stack
    }
    public DoneeManagementUI(DoneeControl doneecontrol, DonationControl donationcontrol, DonorController donorcontrol, DonationManagementUI donationui) {
        this.doneecontrol = doneecontrol;
        this.donationcontrol = donationcontrol;
        this.donorcontrol = donorcontrol;
        this.donationui = donationui;
    }


    public void AddDonation() {
    Scanner input = new Scanner(System.in);

    System.out.print("Please input the Donee ID to add the Donation: ");
    String doneeid = input.nextLine();
    Donee donee = doneecontrol.searchDonee(doneeid);

    // Check if the donee is found
    if (donee != null) {
        System.out.println("Donee found. Proceeding to add donation...");

        // Select a donation interactively
        Donation selectedDonation = donationcontrol.addDonationToDonee();  // This method already displays and allows the user to select

        if (selectedDonation != null) {
            // Check if the donation is already assigned to the donee
            if (donee.hasDonation(selectedDonation.getDonationID())) {
                System.out.println("Donation with ID: " + selectedDonation.getDonationID() + " already exists for this Donee.");
            } else {
                // Set the Donee for the selected Donation
                setDonationtoDonee(doneeid, selectedDonation);  // This method already adds the donation to the Donee

                // No need to add it again here, as setDonationtoDonee handles that
                System.out.println("Donation with ID: " + selectedDonation.getDonationID() + " has been added to Donee: " + doneeid);
            }
        } else {
            System.out.println("No donation was selected or added.");
        }
    } else {
        System.out.println("Donee not found. Cannot proceed.");
    }
}


    public Donee setDonationtoDonee(String doneeID, Donation donation) {
    // Search for the donee by doneeID
    Donee donee = doneecontrol.searchDonee(doneeID);

    // Check if donee exists
    if (donee == null) {
        System.out.println("Donee with ID " + doneeID + " not found.");
        return null;
    }

    // Add the donation to the donee (no need to remove and re-add the donee)
    donee.addDonation(donation);

    // Assign the Donee to the provided Donation object
    donation.setDonee(donee);

    // Update donee in the control if necessary (depends on how your system is set up)
    doneecontrol.updateDonation(donee,donation);

    // Print success message
    System.out.println("Donation assigned to Donee: " + donee.getId());

    return donee;
}
    
     
    public Donee Register(){
        // For donee name
                    String name = null;
                    do {
                        try {
                            System.out.print("Enter Donee Name: ");
                            name = input.nextLine();
                            if (name.length() < 5 || !name.matches("^[a-zA-Z ]+$")) {
                                throw new IllegalArgumentException("Name must be at least 5 characters.");
                            }
                            x = 0;
                        } catch (Exception e) {
                            System.out.println("Error: " + e.getMessage());
                            x = 1;
                        }
                    } while (x == 1);

                    // For donee phone number
                    String phoneNo;
                    
                        do {System.out.print("Enter Donee Phone Number: ");
                        phoneNo = input.nextLine();
                        try {
                            if (phoneNo.length() == 10 && phoneNo.matches("\\d+")) {
                                x = 0;
                            } else {
                                throw new IllegalArgumentException("Invalid phone number format(must be 10 digits).");
                            }
                        } catch (Exception e) {
                            System.out.println("Error: " + e.getMessage());
                            x = 1;
                        }
                    } while (x == 1);

                    // For donee type
                    String type;
                                 
                        System.out.print("Enter Donee Type (Individual / Organization / Family): ");
                        do {type = input.nextLine();
                        type=type.toLowerCase();
                        switch (type) {
                            case "individual":
                                x=0;
                                break;
                            case "organization": 
                                x=0;
                                break;
                            case "family": 
                                x=0;
                                break;
                            default:
                                System.out.print("Invalid type. Please enter 'Individual' / 'Organization' / 'Family' :");
                                x = 1;
                                break;
                        }
                    } while (x == 1);

                    // Generate random ID and append to the prefix
                    String id = "N" + (int) (Math.random() * 9000 + 1000);

                    // For donee monthly income
                    double monthlyIncome = 0.0;
                  
                            System.out.print("Enter Donee Monthly Income: ");
                              do {String incomeInput = input.nextLine();
                            if (incomeInput.matches("\\d+\\.\\d{2}")) {
                            monthlyIncome = Double.parseDouble(incomeInput);
                            x = 0;  // Input is valid
                    } else {
                        System.out.print("Invalid input. Please enter a valid number with exactly two decimal places:");
                        x = 1; // Invalid input, continue the loop
                    }
                } while (x == 1);

                    // For donee address
                    String address;
                    
                        System.out.print("Enter Donee Address: ");
                        do {address = input.nextLine();
                        if (address.length() >=10) {
                            x = 0;
                        } else {
                            System.out.print("Address must be exactly 10 characters long:");
                            x = 1;
                        }
                    } while (x == 1);
                    newdonee=new Donee(id, name, phoneNo, type, monthlyIncome, address);
                    doneecontrol.addDonee(newdonee);
                    System.out.println("The Donee ID is "+id);
                    // Create the donee object
                    return newdonee;
                    
                    
    }



    public void removedonee(){
        System.out.print("Enter Donee ID to remove: ");
                    String removeId = input.nextLine();
                    doneecontrol.removeDonee(removeId);
    }
    
    public void searchDonee(){
        System.out.print("Enter Donee ID to search: ");
                    String searchId = input.nextLine();
                    Donee foundDonee = doneecontrol.searchDonee(searchId);
                    if (foundDonee != null) {
                   System.out.println("DONEE DETAIL:");
                    System.out.println("--------------  ------------------------  -------------------  -------------------  ------------");    
                    System.out.printf("%-15s %-25s %-20s %-20s %-12s %n",
                    "Donee ID", "Name", "Phone No", "Type", "DonationID");
                    System.out.println("--------------  ------------------------  -------------------  -------------------  ------------");
                         System.out.println(foundDonee);
                    }
    }

    public void FilterDonee(){
        System.out.print("Enter Donee Type to filter (Individual / Organization /Family): ");
                    String filterType = input.nextLine();
                    StackInterface<Donee> filteredDonees = doneecontrol.filterDonees(filterType);
                    System.out.println("DONEE TYPE : "+filterType );
                    System.out.println("--------------  ------------------------  -------------------  -------------------  ------------");
                    System.out.printf("%-15s %-25s %-20s %-20s %-12s %n",
                    "Donee ID", "Name", "Phone No", "Type", "DonationID");
                    System.out.println("--------------  ------------------------  -------------------  -------------------  ------------");
                    while (!filteredDonees.isEmpty()) {

                        System.out.println(filteredDonees.pop());
                    }
    }
    
public void start() {

    while (true) {
        System.out.println("=========================================================================="); 
        // Always show the menu at the start of each loop iteration
        System.out.println("                          Donee Management Subsystem                    ");
        System.out.println("==========================================================================");
        System.out.println("1. Add a new Donee");
        System.out.println("2. Remove a Donee");
        System.out.println("3. Update Donee Details");
        System.out.println("4. Search Donee Details");
        System.out.println("5. List All Donees ");
        System.out.println("6. Filter Donees");
        System.out.println("7. Select Donation");
        System.out.println("8. Generate Summary Reports");
        System.out.println("9. Return to Main Menu");
        
        option = 0;
        do {
            try {
                System.out.print("Please choose an option: ");
                String InputOption = input.nextLine();
                option = Integer.parseInt(InputOption);
                if (option < 1 || option > 9) {
                    System.out.println("Invalid option. Please choose a number between 1 and 9.");
                    x = 1;
                } else {
                    x = 0; // Input is valid
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Invalid input. Please enter a number between 1 and 9.");
                x = 1;
            }
        } while (x == 1);
        clear.clearScreen();
        // Process the user's option choice
        switch (option) {
            case 1:
                Register();
                clear.clearScreen();
                break;
            case 2:
                removedonee();
                clear.clearScreen();
                break;
            case 3:
                doneecontrol.updateDonee();
                clear.clearScreen();
                break;
            case 4:
                searchDonee();
                clear.clearScreen();
                break;
            case 5:
                doneecontrol.listDonees();
                clear.clearScreen();
                break;
            case 6:
                FilterDonee();
                clear.clearScreen();
                break;
            case 7:
                AddDonation();
                clear.clearScreen();
                break;
            case 8:
    System.out.println("1. Report 1");
    System.out.println("2. Report 2");
    System.out.print("Please Select The Report: ");
    
    do {
        String selectedReport = input.nextLine().trim(); // Get input and remove any surrounding spaces
        if (selectedReport.isEmpty()) { // Check if the input is empty
            System.out.print("Input cannot be empty. Please enter a valid number : ");
            x = 1; // Keep looping
        } else {
            try {
                int selectedReportInt = Integer.parseInt(selectedReport); // Parse the input into an integer
                clear.clearScreen();
                switch (selectedReportInt) {
                    case 1:
                        doneecontrol.generateSummaryReportone();
                        clear.clearScreen();
                        x = 0; // Exit loop after successful selection
                        break;
                    case 2:
                        doneecontrol.generateSummaryReportTwo();
                        clear.clearScreen();
                        x = 0; // Exit loop after successful selection
                        break;
                    default:
                        System.out.println("Please enter a correct number (1 or 2):");
                        x = 1; // Keep looping for invalid number
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number.");
                x = 1; // Keep looping for invalid input
            }
        }
    } while (x == 1);
    
    break;

            case 9:
                
                System.out.println("Returning to the main menu...");
                clear.clearScreen();
                return; 
                // Exit the current method to return to the caller
            default:
                System.out.println("Invalid option. Please try again.");
        }

    }
}

}




