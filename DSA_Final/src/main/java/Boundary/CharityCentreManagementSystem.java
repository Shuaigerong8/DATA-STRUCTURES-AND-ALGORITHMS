package Boundary;

import Control.*;
import Data.VolunteerData;
import java.util.Scanner;

public class CharityCentreManagementSystem {

    public static void main(String[] args) {
        DonationControl donationControl = new DonationControl(100);
        DonorController donorController = new DonorController();

        GenerateReportUI generateReportUI = new GenerateReportUI();
        GenerateReport generateReport = new GenerateReport(generateReportUI);

        DonationManagementUI donationUI = new DonationManagementUI(donationControl, donorController, generateReport);
        DonorManagementUI donorUI = new DonorManagementUI(donorController, donationUI, donationControl, generateReport);
        DoneeControl doneeControl = new DoneeControl();
        DoneeManagementUI doneeUI = new DoneeManagementUI(doneeControl, donationControl, donorController, donationUI);
        EventManager eventManager = EventManager.getInstance();
        VolunteerManager volunteerManager = VolunteerManager.getInstance();
        CombineManagementUI managementUI = new CombineManagementUI(eventManager);
        VolunteerData dataGenerator = new VolunteerData(volunteerManager);
        dataGenerator.generateVolunteerData();

        
        doneeControl.Setdonee();
        try (Scanner scanner = new Scanner(System.in)) {
            int choice;

            do {
                System.out.println("==========================================================================");
                System.out.println("                    Charity Centre Management System                      ");
                System.out.println("==========================================================================");
                System.out.println("1. Donor Management");
                System.out.println("2. Donation Management");
                System.out.println("3. Donee Management");
                System.out.println("4. Event Management");
                System.out.println("5. Volunteer Management");
                System.out.println("6. Exit");

                while (true) {
                    System.out.print("Enter your choice (1-6): ");
                    if (scanner.hasNextInt()) {
                        choice = scanner.nextInt();
                        scanner.nextLine(); // Consume newline
                        if (choice >= 1 && choice <= 6) {
                            break;
                        } else {
                            System.out.println("Invalid choice. Please enter a number between 1 and 6.");
                        }
                    } else {
                        System.out.println("Invalid input. Please enter a number between 1 and 6.");
                        scanner.next(); 
                    }
                }

                switch (choice) {
                    case 1 ->
                        donorUI.start();
                    case 2 ->
                        donationUI.start();
                    case 3 ->
                        doneeUI.start();
                    case 4 ->
                        managementUI.displayEventManagementMenu();
                    case 5 ->
                        managementUI.displayVolunteerManagementMenu();
                    case 6 ->
                        System.out.println("Exiting...");
                }
            } while (choice != 6);
        }
    }
}
