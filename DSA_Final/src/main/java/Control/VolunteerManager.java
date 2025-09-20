/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Control;

import Entity.Volunteer;
import Control.EventManager;
import Entity.Event;
import ADT.ArrayListCollection;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class VolunteerManager {

   private static VolunteerManager instance;

    private ArrayListCollection<Volunteer> volunteers;

    private static final int INITIAL_CAPACITY = 10;

    public VolunteerManager() {
        volunteers = new ArrayListCollection<>();

    }
    public static VolunteerManager getInstance() {
        if (instance == null) {
            instance = new VolunteerManager();
        }
        return instance;
    }

    private EventManager eventManager = EventManager.getInstance();

    private ArrayListCollection<Event> events = eventManager.getEvents();

    public Event searchEventById(String eventId) {
        if (events == null) {
            System.out.println("Events collection is null!");
            return null;
        }
        for (Event event : events) {
            if (event.getEventId().equals(eventId)) {
                return event;
            }
        }

        return null;
    }

    public void assignVolunteerToEvent(int volunteerId, String eventId) {
        Volunteer volunteer = getVolunteerById(volunteerId);
        if (volunteer == null) {
            System.out.println("Volunteer not found.");
            return;
        }

        Event event = eventManager.searchEventById(eventId);
        if (event == null) {
            System.out.println("Event not found.");
            return;
        }

        volunteer.addEvent(event);
    }

    public boolean isVolunteerAssignedToEvent(int volunteerId, String eventId) {
        Event[] events = getEventsByVolunteer(volunteerId);
        for (Event event : events) {
            if (event.getEventId().equals(eventId)) {
                return true; 
            }
        }
        return false;  
    }

    
    public Event[] getEventsByVolunteer(int volunteerId) {
        Volunteer volunteer = getVolunteerById(volunteerId);
        if (volunteer != null) {
            return volunteer.getEvents();
        }
        return new Event[0];
    }

    public Volunteer[] getAllVolunteers() {
        Volunteer[] currentVolunteers = new Volunteer[volunteers.size()];
        for (int i = 0; i < volunteers.size(); i++) {
            currentVolunteers[i] = volunteers.get(i);
        }
        return currentVolunteers;
    }

    // Filter volunteers based on event
    public Volunteer[] filterVolunteersByEvent(String eventId, String eventName) {
        ArrayListCollection<Volunteer> filteredVolunteers = new ArrayListCollection<>();
        for (int i = 0; i < volunteers.size(); i++) {
            Volunteer volunteer = volunteers.get(i);
            Event[] events = volunteer.getEvents();
            for (Event event : events) {
                if (event.getEventId().equals(eventId) || event.getEventName().equalsIgnoreCase(eventName)) {
                    filteredVolunteers.add(volunteer);
                    break;
                }
            }
        }
        Volunteer[] result = new Volunteer[filteredVolunteers.size()];
        for (int i = 0; i < filteredVolunteers.size(); i++) {
            result[i] = filteredVolunteers.get(i);
        }
        return result;
    }

    public Volunteer[] filterVolunteersByGender(String gender) {
        ArrayListCollection<Volunteer> filteredVolunteers = new ArrayListCollection<>();
        for (int i = 0; i < volunteers.size(); i++) {
            Volunteer volunteer = volunteers.get(i);
            if (volunteer.getGender().equalsIgnoreCase(gender)) {
                filteredVolunteers.add(volunteer);
            }
        }
        Volunteer[] result = new Volunteer[filteredVolunteers.size()];
        for (int i = 0; i < filteredVolunteers.size(); i++) {
            result[i] = filteredVolunteers.get(i);
        }
        return result;
    }
    
    public Volunteer[] filterVolunteersByAge(int minAge, int maxAge) {
        ArrayListCollection<Volunteer> filtered = new ArrayListCollection<>();
        for (int i = 0; i < volunteers.size(); i++) {
            Volunteer volunteer = volunteers.get(i);
            if (volunteer.getAge() >= minAge && volunteer.getAge() <= maxAge) {
                filtered.add(volunteer);
            }
        }
        Volunteer[] result = new Volunteer[filtered.size()];
        for (int i = 0; i < filtered.size(); i++) {
            result[i] = filtered.get(i);
        }
        return result;
    }

    public Volunteer getVolunteerById(int id) {
        for (int i = 0; i < volunteers.size(); i++) {
            if (volunteers.get(i).getId() == id) {
                return volunteers.get(i);
            }
        }
        return null;
    }

    public Volunteer getVolunteerByName(String name) {
        for (int i = 0; i < volunteers.size(); i++) {
            if (volunteers.get(i).getName().equalsIgnoreCase(name)) {
                return volunteers.get(i);
            }
        }
        return null;
    }

    public Volunteer getVolunteerByEmail(String email) {
        for (int i = 0; i < volunteers.size(); i++) {
            if (volunteers.get(i).getEmail().equalsIgnoreCase(email)) {
                return volunteers.get(i);
            }
        }
        return null;
    }
    public Volunteer getVolunteerByPhoneNumber(String phoneNumber) {
        for (int i = 0; i < volunteers.size(); i++) {
            if (volunteers.get(i).getPhoneNumber().equals(phoneNumber)) {
                return volunteers.get(i);
            }
        }
        return null;
    }

    public void addVolunteer(Volunteer volunteer) {
        volunteers.add(volunteer);
    }

    public boolean removeVolunteer(int id) {
        for (int i = 0; i < volunteers.size(); i++) {
            if (volunteers.get(i).getId() == id) {
                volunteers.remove(i);
                return true;
            }
        }
        return false;
    }
    public void generateSummaryReport() {
        System.out.println("================================================================================");
        System.out.println("|                            Volunteer Summary Report                          |");
        System.out.println("================================================================================");

        Volunteer[] allVolunteers = getAllVolunteers();
        int totalVolunteers = allVolunteers.length;

        // Summary for each volunteer
        for (Volunteer volunteer : allVolunteers) {
            Event[] events = getEventsByVolunteer(volunteer.getId());
            System.out.printf("| Volunteer ID: %-4d Name: %-20s Gender: %-8s |\n", 
                              volunteer.getId(), volunteer.getName(), volunteer.getGender());
            System.out.printf("| Assigned to %d event(s): ", events.length);

            // Display event IDs
            for (int i = 0; i < events.length; i++) {
                System.out.print(events[i].getEventId());
                if (i < events.length - 1) {
                    System.out.print(", ");
                }
            }
            System.out.println(" ");
            System.out.println("================================================================================");
        }

        // Total volunteers
        System.out.printf("| Total Volunteers: %d                                        |\n", totalVolunteers);
        System.out.println("================================================================================");

        // Print time
        printTime();
    }

    public void displayTop10Volunteers() {
    Volunteer[] allVolunteers = getAllVolunteers();

    // Sorting volunteers by the number of events they participated in
    for (int i = 0; i < allVolunteers.length - 1; i++) {
        for (int j = 0; j < allVolunteers.length - 1 - i; j++) {
            if (getEventsByVolunteer(allVolunteers[j].getId()).length 
                < getEventsByVolunteer(allVolunteers[j + 1].getId()).length) {
                Volunteer temp = allVolunteers[j];
                allVolunteers[j] = allVolunteers[j + 1];
                allVolunteers[j + 1] = temp;
            }
        }
    }

    // Print header、
    System.out.println("====================================================================");
    System.out.println("|                          Top 10 Volunteers                        |");
    System.out.println("====================================================================\n");
    System.out.println("====================================================================");
    System.out.printf("| %3s | %-10s | %-20s | %-8s |\n", "Rank", "Volunteer ID", "Name", "Events");
    System.out.println("====================================================================");

    int limit = Math.min(10, allVolunteers.length);
    for (int i = 0; i < limit; i++) {
        Volunteer volunteer = allVolunteers[i];
        int eventCount = getEventsByVolunteer(volunteer.getId()).length;
        System.out.printf("| %-3d | %-12d | %-20s | %-8d |\n", 
                          i + 1, volunteer.getId(), volunteer.getName(), eventCount);
        System.out.println("--------------------------------------------------------------------");
    }

    System.out.println("====================================================================");

    // Print time
    printTime();
}


    private void printTime() {
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("EEEE, d MMMM yyyy, hh:mma");
        String formattedDateTime = now.format(formatter);
        System.out.printf("\nGenerated at: %s\n", formattedDateTime);
        System.out.println("===================================================");
    }
}

    

