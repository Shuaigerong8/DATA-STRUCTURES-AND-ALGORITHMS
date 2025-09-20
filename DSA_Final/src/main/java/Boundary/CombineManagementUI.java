/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Boundary;

/**
 *
 * @author NelsonTay
 */
import Entity.Event;
import Control.EventManager;
import Entity.Volunteer;
import Control.VolunteerManager;
import java.util.Scanner;
import java.util.InputMismatchException;
import Data.VolunteerData;
import utility.ClearScreen;
import Data.Data;
import ADT.EventPriorityQueue;

public class CombineManagementUI {

    private EventManager eventManager;
    private VolunteerManager volunteerManager;
    private Scanner scanner;

    public CombineManagementUI(EventManager eventManager) {
        this.eventManager = eventManager;
        this.volunteerManager = new VolunteerManager();
        this.scanner = new Scanner(System.in);
    }

    public CombineManagementUI() {
        this.eventManager = EventManager.getInstance();
        this.volunteerManager = new VolunteerManager();
        this.scanner = new Scanner(System.in);
    }

    // Event Management Menu
    public void displayEventManagementMenu() {
        int choice;
        do {
            ClearScreen.clearScreen();
            System.out.println("====================================");
            System.out.println("         EVENT MANAGEMENT MENU      ");
            System.out.println("====================================");
            System.out.println("1. Add a New Event");
            System.out.println("2. Remove an Event");
            System.out.println("3. Search an Event");
            System.out.println("4. Amend an Event Details");
            System.out.println("5. List All Events");
            System.out.println("6. Process Next Event");
            System.out.println("7. Remove Event from Volunteer");
            System.out.println("8. List All Events for Volunteer");
            System.out.println("9. Generate Summary Report");
            System.out.println("10. Exit");

            choice = getValidMenuChoice(1, 10);
            switch (choice) {
                case 1:
                    addNewEvent();
                    break;
                case 2:
                    removeEvent();
                    break;
                case 3:
                    searchEvent();
                    break;
                case 4:
                    amendEvent();
                    break;
                case 5:
                    listAllEvents();
                    break;
                case 6:
                    processNextEvent();
                    break;
                case 7:
                    removeEventFromVolunteer();
                    break;
                case 8:
                    listEventsForVolunteer();
                    break;
                case 9:
                    generateSummaryReport();
                    break;
                case 10:
                    System.out.println("Returning to main menu...");
                    ClearScreen.clearScreen();
                    break;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        } while (choice != 10);
    }

    // Volunteer Management Menu
    public void displayVolunteerManagementMenu() {
        int choice;
        VolunteerData dataGenerator = new VolunteerData(volunteerManager);
        dataGenerator.generateVolunteerData();

        do {
            ClearScreen.clearScreen();
            System.out.println("\n===============================");
            System.out.println(" Volunteer Management System ");
            System.out.println("===============================");
            System.out.println("1. Add Volunteer");
            System.out.println("2. Remove Volunteer");
            System.out.println("3. View Volunteer");
            System.out.println("4. Update Volunteer");
            System.out.println("5. List All Volunteers");
            System.out.println("6. Assign Volunteer to Event");
            System.out.println("7. View Events by Volunteer");
            System.out.println("8. Filter Volunteers by Event");
            System.out.println("9. Filter Volunteers by Age");
            System.out.println("10. Filter Volunteers by Gender");
            System.out.println("11. Generate Summary Report");
            System.out.println("12. Top 10 Volunteer Ranking");
            System.out.println("13. Exit");
            System.out.println("===============================");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine();  // Consume newline

            switch (choice) {
                case 1:
                    addVolunteer();
                    break;
                case 2:
                    removeVolunteer();
                    break;
                case 3:
                    viewVolunteer();
                    break;
                case 4:
                    updateVolunteer();
                    break;
                case 5:
                    viewAllVolunteers();
                    break;
                case 6:
                    assignVolunteerToEvent();
                    break;
                case 7:
                    viewEventsByVolunteer();
                    break;
                case 8:
                    filterVolunteersByEvent();
                    break;
                case 9:
                    filterVolunteersByAge();
                    break;
                case 10:
                    filterVolunteersByGender();
                    break;
                case 11:
                    generateVolunteerSummaryReport();
                    break;
                case 12:
                    displayTop10Volunteers();
                    break;
                case 13:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        } while (choice != 13);
    }

    private void filterVolunteersByGender() {
        String gender;
        System.out.println("===============================");
        System.out.println("Filter Volunteers by Gender");
        System.out.println("===============================");
        // Gender validation
        while (true) {

            System.out.print("Enter Gender to filter (Male/Female): ");
            gender = scanner.nextLine();
            if (gender.equalsIgnoreCase("Male") || gender.equalsIgnoreCase("Female")) {
                break;
            } else {
                System.out.println("Invalid Gender. Please enter 'Male', 'Female'.");
            }
        }

        Volunteer[] filteredVolunteers = volunteerManager.filterVolunteersByGender(gender);
        if (filteredVolunteers.length == 0) {
            System.out.println("No volunteers found with gender: " + gender);
        } else {
            System.out.println("Volunteers with gender " + gender + ":");
            for (Volunteer volunteer : filteredVolunteers) {
                System.out.println("=====================================================================================================================================================");
                System.out.printf("| %-12s | %-12s | %-20s | %-5s | %-45s | %-15s | %-6s |\n",
                        "Volunteer ID", "Name", "Email", "Age", "Address", "Phone Number", "Gender");
                System.out.println("=====================================================================================================================================================");
                System.out.println(volunteer);
                System.out.println("=====================================================================================================================================================");
            }
        }
    }

    // Event Management Methods (Already combined from the provided code)
    private void addNewEvent() {
        String eventId;
        do {
            ClearScreen.clearScreen();
            System.out.println("====================================");
            System.out.println("            ADD  EVENT              ");
            System.out.println("====================================");
            System.out.print("Enter Event ID (format: Exxx): ");
            eventId = scanner.nextLine();
        } while (!eventId.matches("E\\d{3}"));

        String eventName;
        do {
            System.out.print("Enter Event Name: ");
            eventName = scanner.nextLine();
            if (eventName.isEmpty()) {
                System.out.println("Event name cannot be empty. Please enter a valid event name.");
            }
        } while (eventName.isEmpty());

        int priority = getValidPriority();

        String eventDate;
        do {
            System.out.print("Enter Event Date (YYYY-MM-DD): ");
            eventDate = scanner.nextLine();
            if (!eventDate.matches("\\d{4}-\\d{2}-\\d{2}")) {
                System.out.println("Invalid date format. Please use YYYY-MM-DD.");
            }
        } while (!eventDate.matches("\\d{4}-\\d{2}-\\d{2}"));

        boolean isAdded = eventManager.addNewEvent(eventId, eventName, priority, eventDate);
        if (isAdded) {
            System.out.println("Event added successfully!");
        } else {
            System.out.println("Failed to add event. Please check your inputs.");
        }
    }

    private void removeEvent() {
        ClearScreen.clearScreen();
        System.out.println("====================================");
        System.out.println("           REMOVE  EVENT            ");
        System.out.println("====================================");
        int option = getValidOption("Remove by (1) Event ID or (2) Event Name? Enter 1 or 2: ");
        String identifier;
        boolean isById = option == 1;

        if (isById) {
            do {
                System.out.print("Enter Event ID to remove: ");
                identifier = scanner.nextLine();
                if (!identifier.matches("E\\d{3}")) {
                    System.out.println("Invalid Event ID format. Please use format: Exxx.");
                }
            } while (!identifier.matches("E\\d{3}"));
        } else {
            do {
                System.out.print("Enter Event Name to remove: ");
                identifier = scanner.nextLine();
                if (identifier.isEmpty()) {
                    System.out.println("Event name cannot be empty. Please enter a valid event name.");
                }
            } while (identifier.isEmpty());
        }

        boolean isRemoved = eventManager.removeEvent(identifier, isById);
        if (!isRemoved) {
            System.out.println("Failed to remove event.");
        } else {
            System.out.println("Event removed successfully!");
        }
    }

    private void searchEvent() {
        ClearScreen.clearScreen();
        System.out.println("====================================");
        System.out.println("            SEARCH  EVENT           ");
        System.out.println("====================================");
        int option = getValidOption("Search by (1) Event ID or (2) Event Name? Enter 1 or 2: ");
        String identifier;
        boolean isById = option == 1;

        if (isById) {
            do {
                System.out.print("Enter Event ID to search: ");
                identifier = scanner.nextLine();
                if (!identifier.matches("E\\d{3}")) {
                    System.out.println("Invalid Event ID format. Please use format: Exxx.");
                }
            } while (!identifier.matches("E\\d{3}"));
        } else {
            do {
                System.out.print("Enter Event Name to search: ");
                identifier = scanner.nextLine();
                if (identifier.isEmpty()) {
                    System.out.println("Event name cannot be empty. Please enter a valid event name.");
                }
            } while (identifier.isEmpty());
        }

        Event event = isById ? eventManager.searchEventById(identifier) : eventManager.searchEventByName(identifier);
        if (event != null) {
            System.out.println("Event found: \n" + event);
        } else {
            System.out.println("Event not found.");
        }
    }

    private void amendEvent() {
        ClearScreen.clearScreen();
        System.out.println("====================================");
        System.out.println("            AMEND  EVENT            ");
        System.out.println("====================================");
        int option = getValidOption("Amend by (1) Event ID or (2) Event Name? Enter 1 or 2: ");
        String identifier;
        boolean isById = option == 1;

        if (isById) {
            do {
                System.out.print("Enter Event ID to amend: ");
                identifier = scanner.nextLine();
                if (!identifier.matches("E\\d{3}")) {
                    System.out.println("Invalid Event ID format. Please use format: Exxx.");
                }
            } while (!identifier.matches("E\\d{3}"));
        } else {
            do {
                System.out.print("Enter Event Name to amend: ");
                identifier = scanner.nextLine();
                if (identifier.isEmpty()) {
                    System.out.println("Event name cannot be empty. Please enter a valid event name.");
                }
            } while (identifier.isEmpty());
        }

        String newEventName;
        do {
            System.out.print("Enter new Event Name: ");
            newEventName = scanner.nextLine();
            if (newEventName.isEmpty()) {
                System.out.println("Event name cannot be empty. Please enter a valid event name.");
            }
        } while (newEventName.isEmpty());

        int newPriority = getValidPriority();

        String newEventDate;
        do {
            System.out.print("Enter new Event Date (YYYY-MM-DD): ");
            newEventDate = scanner.nextLine();
            if (!newEventDate.matches("\\d{4}-\\d{2}-\\d{2}")) {
                System.out.println("Invalid date format. Please use YYYY-MM-DD.");
            }
        } while (!newEventDate.matches("\\d{4}-\\d{2}-\\d{2}"));

        boolean isAmended = eventManager.amendEvent(identifier, newEventName, newPriority, newEventDate, isById);
        if (isAmended) {
            System.out.println("Event amended successfully!");
        } else {
            System.out.println("Failed to amend event. Please check your inputs.");
        }
    }

    private void listAllEvents() {
        ClearScreen.clearScreen();
        System.out.println("==========================");
        System.out.println("      ALL  THE  EVENTS    ");
        System.out.println("==========================");
        eventManager.listAllEvents();
    }

    private void processNextEvent() {
        ClearScreen.clearScreen();
        eventManager.processNextEvent();
    }

    private void removeEventFromVolunteer() {
        ClearScreen.clearScreen();
        System.out.println("==============================================");
        System.out.println("      REMOVE  EVENT  FROM  THE  VOLUNTEER     ");
        System.out.println("==============================================");
        int volunteerId;
        do {
            System.out.print("Enter Volunteer ID: ");
            while (!scanner.hasNextInt()) {
                System.out.println("Invalid input. Please enter a valid Volunteer ID.");
                scanner.next();
            }
            volunteerId = scanner.nextInt();
            scanner.nextLine(); // Consume newline
        } while (volunteerId <= 0);

        Volunteer volunteer = volunteerManager.getVolunteerById(volunteerId);
        if (volunteer == null) {
            System.out.println("Volunteer not found.");
            return;
        }

        String eventId;
        do {
            System.out.print("Enter Event ID to remove: ");
            eventId = scanner.nextLine();
            if (!eventId.matches("E\\d{3}")) {
                System.out.println("Invalid Event ID format. Please use format: Exxx.");
            }
        } while (!eventId.matches("E\\d{3}"));

        Event[] events = volunteer.getEvents();
        boolean eventRemoved = false;

        // Find and remove the event
        for (int i = 0; i < events.length; i++) {
            if (events[i].getEventId().equals(eventId)) {
                volunteer.removeEvent(i);  // Remove event using the new method
                eventRemoved = true;
                break;
            }
        }

        if (eventRemoved) {
            System.out.println("Event " + eventId + " removed from Volunteer ID " + volunteerId);
        } else {
            System.out.println("Event not found for this volunteer.");
        }
    }

    private void listEventsForVolunteer() {
        ClearScreen.clearScreen();
        System.out.println("==================================================");
        System.out.println("      EVENT  PARTICIPATED  BY  THE  VOLUNTEER     ");
        System.out.println("==================================================");
        System.out.print("Enter Volunteer ID: ");
        int volunteerId = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        Volunteer volunteer = volunteerManager.getVolunteerById(volunteerId);
        if (volunteer == null) {
            System.out.println("Volunteer not found.");
            return;
        }

        Event[] events = volunteer.getEvents();

        if (events.length == 0) {
            System.out.println("No events assigned to this volunteer.");
        } else {
            System.out.println("Events assigned to Volunteer ID " + volunteerId + ":");
            for (Event event : events) {
                System.out.println(event);
            }
        }
    }

    private void generateSummaryReport() {
        ClearScreen.clearScreen();
        eventManager.generateSummaryReport();
    }

    // Volunteer Management Methods
    private void addVolunteer() {
        System.out.println("\n===============================");
        System.out.println("        Add Volunteer          ");
        System.out.println("===============================");
        int id = -1;
        while (true) {
            System.out.print("Enter Volunteer ID : ");
            if (scanner.hasNextInt()) {
                id = scanner.nextInt();
                scanner.nextLine();
                if (isValidId(id)) {
                    if (volunteerManager.getVolunteerById(id) == null) {
                        break;
                    } else {
                        System.out.println("A volunteer with this ID already exists. Please enter a different ID.");
                    }
                } else {
                    System.out.println("Invalid ID. It must be a positive number.");
                }
            } else {
                System.out.println("Invalid input. Please enter a number.");
                scanner.next();
            }

        }

// Name Validation (No numbers allowed)
        String name;
        while (true) {
            System.out.print("Enter Name: ");
            name = scanner.nextLine();
            if (name.matches("[a-zA-Z ]+")) {
                break;
            } else {
                System.out.println("Invalid Name. It should not contain numbers and cannot be empty or contain only spaces.");
            }
        }

// Email Validation
        String email;
        while (true) {
            System.out.print("Enter Email: ");
            email = scanner.nextLine();
            if (isValidEmail(email)) {
                break;
            } else {
                System.out.println("Invalid Email. Please enter a valid email address.");
            }
        }

// Age Validation (1-100)
        int age = -1;
        while (true) {
            System.out.print("Enter Age: ");
            if (scanner.hasNextInt()) {
                age = scanner.nextInt();
                scanner.nextLine();
                if (age > 0 && age <= 100) {
                    break;
                } else {
                    System.out.println("Invalid Age. Please enter a number between 1 and 100.");
                }
            } else {
                System.out.println("Invalid input. Please enter a number.");
                scanner.next();
            }
        }

// Address (No validation other than being non-empty)
        System.out.print("Enter Address: ");
        String address = scanner.nextLine();

// Phone Number Validation (10 digits)
        String phoneNumber;
        while (true) {
            System.out.print("Enter Phone Number: ");
            phoneNumber = scanner.nextLine();
            if (phoneNumber.matches("\\d{10}")) {
                break;
            } else {
                System.out.println("Invalid Phone Number. It must be exactly 10 digits.");
            }
        }

        String gender;
        while (true) {
            System.out.print("Enter Gender (Male/Female): ");
            gender = scanner.nextLine();
            if (gender.equalsIgnoreCase("Male") || gender.equalsIgnoreCase("Female")) {
                break;
            } else {
                System.out.println("Invalid Gender. Please enter 'Male', 'Female'.");
            }
        }

        Volunteer volunteer = new Volunteer(id, name, email, age, address, phoneNumber, gender);
        volunteerManager.addVolunteer(volunteer);
        System.out.println("Volunteer added successfully.");

    }

    private void removeVolunteer() {
        System.out.print("Enter ID of volunteer to remove: ");
        int id = -1;
        boolean validInput = false;

        while (!validInput) {
            try {
                id = scanner.nextInt();
                scanner.nextLine();  // Consume newline
                validInput = true;
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a valid integer.");
                scanner.nextLine();
                return;
            }
        }

        if (volunteerManager.removeVolunteer(id)) {
            System.out.println("Volunteer removed successfully.");
        } else {
            System.out.println("Volunteer not found.");
        }

    }

    private void viewVolunteer() {
        System.out.println("View Volunteer by:");
        System.out.println("1. ID");
        System.out.println("2. Name");
        System.out.println("3. Email");
        System.out.println("4. Phone Number");
        System.out.print("Enter your choice: ");

        int choice = -1;
        boolean validChoice = false;

        while (!validChoice) {
            try {
                choice = scanner.nextInt();
                scanner.nextLine();
                if (choice >= 1 && choice <= 4) {
                    validChoice = true;
                } else {
                    System.out.println("Invalid choice. Please enter a number between 1 and 4.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a valid integer.");
                scanner.nextLine();
            }
        }

        Volunteer volunteer = null;

        switch (choice) {
            case 1:
                System.out.print("Enter ID: ");
                int id = -1;
                boolean validId = false;
                while (!validId) {
                    try {
                        id = scanner.nextInt();
                        scanner.nextLine();
                        validId = true;
                    } catch (InputMismatchException e) {
                        System.out.println("Invalid input. Please enter a valid integer ID.");
                        scanner.nextLine();
                        return;
                    }
                }
                volunteer = volunteerManager.getVolunteerById(id);
                break;
            case 2:
                System.out.print("Enter Name: ");
                String name = scanner.nextLine().trim();
                if (name.isEmpty()) {
                    System.out.println("Name cannot be empty.");
                    return;
                }
                volunteer = volunteerManager.getVolunteerByName(name);
                break;
            case 3:
                System.out.print("Enter Email: ");
                String email = scanner.nextLine().trim();
                if (email.isEmpty()) {
                    System.out.println("Email cannot be empty.");
                    return;
                }

                volunteer = volunteerManager.getVolunteerByEmail(email);
                break;
            case 4:
                System.out.print("Enter Phone Number: ");
                String phoneNumber = scanner.nextLine().trim();
                if (phoneNumber.isEmpty()) {
                    System.out.println("Phone Number cannot be empty.");
                    return;
                }

                volunteer = volunteerManager.getVolunteerByPhoneNumber(phoneNumber);
                break;
        }

        if (volunteer != null) {
            System.out.println("=====================================================================================================================================================");
            System.out.printf("| %-12s | %-12s | %-20s | %-5s | %-45s | %-15s | %-6s |\n",
                    "Volunteer ID", "Name", "Email", "Age", "Address", "Phone Number", "Gender");
            System.out.println("=====================================================================================================================================================");
            System.out.println(volunteer);
            System.out.println("=====================================================================================================================================================");
        } else {
            System.out.println("Volunteer not found.");
        }
    }

    private void updateVolunteer() {
        System.out.println("\n===============================");
        System.out.println("        Update Volunteer          ");
        System.out.println("===============================");
        int id = -1;

        // ID Validation
        while (true) {
            System.out.print("Enter ID of volunteer to update: ");
            if (scanner.hasNextInt()) {
                id = scanner.nextInt();
                scanner.nextLine(); // Consume newline
                Volunteer volunteer = volunteerManager.getVolunteerById(id);
                if (volunteer != null) {
                    updateVolunteerDetails(volunteer);  // Separate method for updating details
                    break;
                } else {
                    System.out.println("Volunteer not found.");
                    return;
                }
            } else {
                System.out.println("Invalid input. Please enter a number.");
                scanner.next();
                return;
            }
        }
    }

    private void updateVolunteerDetails(Volunteer volunteer) {
        System.out.println("Current Information: " + volunteer);
        System.out.println("\n===============================");
        System.out.println("Select field to update: ");
        System.out.println("1. Name");
        System.out.println("2. Email");
        System.out.println("3. Age");
        System.out.println("4. Address");
        System.out.println("5. Phone Number");
        System.out.println("6. Gender");
        System.out.print("Enter your choice: ");

        int choice = -1;
        while (true) {
            if (scanner.hasNextInt()) {
                choice = scanner.nextInt();
                scanner.nextLine();  // Consume newline
                if (choice >= 1 && choice <= 6) {
                    break;
                } else {
                    System.out.println("Invalid choice. Please select between 1 and 6.");
                }
            } else {
                System.out.println("Invalid input. Please enter a number.");
                scanner.next();
            }
        }

        switch (choice) {
            case 1:  // Name
                String newName;
                while (true) {
                    System.out.print("Enter new name: ");
                    newName = scanner.nextLine().trim();
                    if (isValidName(newName)) {
                        volunteer.setName(newName);
                        break;
                    } else {
                        System.out.println("Invalid Name. It cannot be empty or contain only spaces.");
                    }
                }
                break;
            case 2:  // Email
                String newEmail;
                while (true) {
                    System.out.print("Enter new email: ");
                    newEmail = scanner.nextLine().trim();
                    if (isValidEmail(newEmail)) {
                        volunteer.setEmail(newEmail);
                        break;
                    } else {
                        System.out.println("Invalid Email. Please enter a valid email address.");
                    }
                }
                break;
            case 3:  // Age
                int newAge = -1;
                while (true) {
                    System.out.print("Enter new age: ");
                    if (scanner.hasNextInt()) {
                        newAge = scanner.nextInt();
                        scanner.nextLine(); // Consume newline
                        if (newAge > 0) {
                            volunteer.setAge(newAge);
                            break;
                        } else {
                            System.out.println("Invalid Age. Please enter a positive number.");
                        }
                    } else {
                        System.out.println("Invalid input. Please enter a number.");
                        scanner.next(); // Clear invalid input
                    }
                }
                break;
            case 4:  // Address
                String newAddress;
                while (true) {
                    System.out.print("Enter new address: ");
                    newAddress = scanner.nextLine().trim();
                    if (!newAddress.isEmpty()) {
                        volunteer.setAddress(newAddress);
                        break;
                    } else {
                        System.out.println("Address cannot be empty.");
                    }
                }
                break;
            case 5:  // Phone Number
                String newPhoneNumber;
                while (true) {
                    System.out.print("Enter new phone number: ");
                    newPhoneNumber = scanner.nextLine().trim();
                    if (isValidPhoneNumber(newPhoneNumber)) {
                        volunteer.setPhoneNumber(newPhoneNumber);
                        break;
                    } else {
                        System.out.println("Invalid Phone Number. Please enter a valid phone number.");
                    }
                }
                break;
            case 6:  // Gender
                String newGender;
                while (true) {
                    System.out.print("Enter new gender (Male/Female): ");
                    newGender = scanner.nextLine().trim();
                    if (isValidGender(newGender)) {
                        volunteer.setGender(newGender);
                        break;
                    } else {
                        System.out.println("Invalid Gender. Please enter 'Male' or 'Female'");
                    }
                }
                break;
        }
        System.out.println("Volunteer information updated successfully.");
    }

    private void viewAllVolunteers() {
        System.out.println("All Volunteers:");
        for (Volunteer volunteer : volunteerManager.getAllVolunteers()) {
            if (volunteer != null) {
                System.out.println("=====================================================================================================================================================");
                System.out.printf("| %-12s | %-12s | %-20s | %-5s | %-45s | %-15s | %-6s |\n",
                        "Volunteer ID", "Name", "Email", "Age", "Address", "Phone Number", "Gender");
                System.out.println("=====================================================================================================================================================");
                System.out.println(volunteer);
                System.out.println("=====================================================================================================================================================");
            } else {
                System.out.println("No volunteer.");
            }
        }
    }

    private void assignVolunteerToEvent() {
        int volunteerId = -1;

        // Volunteer ID validation
        while (true) {
            System.out.print("Enter Volunteer ID: ");
            if (scanner.hasNextInt()) {
                volunteerId = scanner.nextInt();
                scanner.nextLine();
                Volunteer volunteer = volunteerManager.getVolunteerById(volunteerId);
                if (volunteer != null) {
                    break;
                } else {
                    System.out.println("Volunteer not found. Please enter a valid Volunteer ID.");
                    return;
                }
            } else {
                System.out.println("Invalid input. Please enter a valid integer for Volunteer ID.");
                scanner.next();
                return;
            }
        }

        String eventId = "";

        // Event ID validation
        while (true) {
            System.out.print("Enter Event ID: ");
            eventId = scanner.nextLine().trim();

            if (!eventId.isEmpty()) {
                Event event = eventManager.searchEventById(eventId);
                if (event != null) {
                    if (!volunteerManager.isVolunteerAssignedToEvent(volunteerId, eventId)) {
                        break;
                    } else {
                        System.out.println("This volunteer is already assigned to the event. Please enter a different Event ID.");
                        return;
                    }
                } else {
                    System.out.println("Event not found. Please enter a valid Event ID.");
                    return;
                }
            } else {
                System.out.println("Event ID cannot be empty. Please enter a valid Event ID.");
            }
        }

        // Assign the volunteer to the event
        volunteerManager.assignVolunteerToEvent(volunteerId, eventId);
        System.out.println("Volunteer assigned to event successfully.");
    }

    private void viewEventsByVolunteer() {
        int volunteerId = -1;

        // Volunteer ID validation
        while (true) {
            System.out.print("Enter Volunteer ID: ");
            if (scanner.hasNextInt()) {
                volunteerId = scanner.nextInt();
                scanner.nextLine();
                Volunteer volunteer = volunteerManager.getVolunteerById(volunteerId);
                if (volunteer != null) {
                    break;  // Valid volunteer ID found
                } else {
                    System.out.println("Volunteer not found. Please enter a valid Volunteer ID.");
                }
            } else {
                System.out.println("Invalid input. Please enter a valid integer for Volunteer ID.");
                scanner.next();
            }
        }

        // Fetch and display events associated with the volunteer
        Event[] events = volunteerManager.getEventsByVolunteer(volunteerId);
        if (events.length == 0) {
            System.out.println("No events assigned to this volunteer.");
        } else {
            System.out.println("Events assigned to volunteer with ID " + volunteerId + ":");
            for (Event event : events) {
                System.out.println(event);
            }
        }
    }

    private void filterVolunteersByEvent() {
        String eventId = "";
        String eventName = "";

        // Event ID validation (optional input)
        while (true) {
            System.out.print("Enter Event ID (or press Enter to skip): ");
            eventId = scanner.nextLine().trim();
            if (eventId.isEmpty() || isValidEventId(eventId)) {
                break;
            } else {
                System.out.println("Invalid Event ID. Please try again or leave blank to skip.");
            }
        }

        // Event Name validation (optional input)
        while (true) {
            System.out.print("Enter Event Name (or press Enter to skip): ");
            eventName = scanner.nextLine().trim();
            if (eventName.isEmpty() || isValidEventName(eventName)) {
                break;
            } else {
                System.out.println("Invalid Event Name. Please try again or leave blank to skip.");
            }
        }

        // Fetch filtered volunteers
        Volunteer[] filteredVolunteers = volunteerManager.filterVolunteersByEvent(eventId, eventName);
        if (filteredVolunteers.length == 0) {
            System.out.println("No volunteers found for the specified event.");
        } else {
            for (Volunteer volunteer : filteredVolunteers) {
                System.out.println("=====================================================================================================================================================");
                System.out.printf("| %-12s | %-12s | %-20s | %-5s | %-45s | %-15s | %-6s |\n",
                        "Volunteer ID", "Name", "Email", "Age", "Address", "Phone Number", "Gender");
                System.out.println("=====================================================================================================================================================");
                System.out.println(volunteer);
                System.out.println("=====================================================================================================================================================");
            }
        }
    }

    private boolean isValidEventId(String eventId) {
        return eventManager.searchEventById(eventId) != null;
    }

    private boolean isValidEventName(String eventName) {
        return eventManager.searchEventByName(eventName) != null;
    }

    private void filterVolunteersByAge() {
        int minAge = -1;
        int maxAge = -1;

        while (true) {
            System.out.print("Enter minimum age: ");
            if (scanner.hasNextInt()) {
                minAge = scanner.nextInt();
                if (minAge >= 0) {
                    break;
                } else {
                    System.out.println("Invalid age. Please enter a positive integer.");
                }
            } else {
                System.out.println("Invalid input. Please enter a valid integer.");
                scanner.next();
            }
        }

        while (true) {
            System.out.print("Enter maximum age: ");
            if (scanner.hasNextInt()) {
                maxAge = scanner.nextInt();
                scanner.nextLine();
                if (maxAge >= minAge) {
                    break;
                } else {
                    System.out.println("Maximum age should be greater than or equal to minimum age.");
                }
            } else {
                System.out.println("Invalid input. Please enter a valid integer.");
                scanner.next();
            }
        }

        Volunteer[] filteredVolunteers = volunteerManager.filterVolunteersByAge(minAge, maxAge);
        if (filteredVolunteers.length == 0) {
            System.out.println("No volunteers found in the specified age range.");
        } else {
            for (Volunteer volunteer : filteredVolunteers) {
                System.out.println("=====================================================================================================================================================");
                System.out.printf("| %-12s | %-12s | %-20s | %-5s | %-45s | %-15s | %-6s |\n",
                        "Volunteer ID", "Name", "Email", "Age", "Address", "Phone Number", "Gender");
                System.out.println("=====================================================================================================================================================");
                System.out.println(volunteer);
                System.out.println("=====================================================================================================================================================");
            }
        }
    }

    private void generateVolunteerSummaryReport() {
        volunteerManager.generateSummaryReport();
    }

    private void displayTop10Volunteers() {
        volunteerManager.displayTop10Volunteers();
    }

    private int getValidMenuChoice(int min, int max) {
        int choice = -1;
        while (choice < min || choice > max) {
            System.out.print("Enter your choice: ");
            while (!scanner.hasNextInt()) {
                System.out.println("Invalid input! Please enter a valid number between " + min + " and " + max + ".");
                System.out.print("Enter your choice: ");
                scanner.next();
            }
            choice = scanner.nextInt();

            scanner.nextLine();
        }
        return choice;
    }

    private int getValidPriority() {
        int priority = -1;
        while (priority < 1 || priority > 10) {
            System.out.print("Enter Event Priority (1-10, where 10 is highest): ");
            while (!scanner.hasNextInt()) {
                System.out.println("Invalid input! Please enter a number between 1 and 10.");
                scanner.next();
            }
            priority = scanner.nextInt();
            scanner.nextLine();
        }
        return priority;
    }

    private int getValidOption(String message) {
    int option = -1;
    while (option != 1 && option != 2) {
        System.out.print(message);
        if (scanner.hasNextInt()) {
            option = scanner.nextInt();
            if (option != 1 && option != 2) {
                System.out.println("Invalid input! Please enter 1 or 2.");
            }
        } else {
            System.out.println("Invalid input! Please enter 1 or 2.");
            scanner.next(); // consume the invalid input
        }
        scanner.nextLine(); // consume the newline character
    }
    return option;
}


    private static boolean isValidId(int id) {
        return id > 0;
    }

    private boolean isValidName(String name) {
        return name != null && !name.trim().isEmpty();
    }

    private boolean isValidEmail(String email) {
        return email != null && email.contains("@") && email.contains(".");
    }

    private boolean isValidPhoneNumber(String phoneNumber) {
        return phoneNumber != null && phoneNumber.matches("\\d+");
    }

    private boolean isValidGender(String gender) {
        return gender != null && (gender.equalsIgnoreCase("Male") || gender.equalsIgnoreCase("Female") || gender.equalsIgnoreCase("Other"));
    }

}
