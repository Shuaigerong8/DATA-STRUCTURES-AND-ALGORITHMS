package Control;

import Entity.Event;
import ADT.ArrayListCollection;
import ADT.EventPriorityQueue;
import Data.Data;
import Entity.Volunteer;
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 *
 * @author NelsonTay
 */
public class EventManager {

    private EventPriorityQueue eventQueue;
    private static EventManager instance;
    private ArrayListCollection<Event> events;
    private ArrayListCollection<Event> event;
    
    public EventManager() {
        eventQueue = new EventPriorityQueue();
        events = new ArrayListCollection<>();
        eventQueue= Data.eventQueue;
    }
    
    
    public ArrayListCollection<Event> getEvents() {
        return events;
    }

    public static EventManager getInstance() {
        if (instance == null) {
            instance = new EventManager();
        }
        return instance;
    }

    public boolean addNewEvent(String eventId, String eventName, int priority, String eventDate) {
        if (searchEventById(eventId) != null) {
            System.out.println("Error: EventID already exists. Please choose a different EventID.");
            return false;
        }
        if (priority < 1 || priority > 10) {
            System.out.println("Error: Priority must be between 1 and 10.");
            return false;
        }
        Event event = new Event(eventId, eventName, priority, eventDate);
        eventQueue.enqueue(event);
        events.add(event);
        return true;
    }

    public Event searchEventById(String eventId) {
        if (events == null) {
            System.out.println("Events collection is null!");
            return null;
        }
        for (Event event : eventQueue) {
            if (event.getEventId().equals(eventId)) {
                return event;
            }
        }
        return null;
    }

    public Event searchEventByName(String eventName) {
        for (Event event : eventQueue) {
            if (event.getEventName().equalsIgnoreCase(eventName)) {
                return event;
            }
        }
        return null; // Event not found
    }

    public boolean amendEvent(String identifier, String newEventName, int newPriority, String newEventDate, boolean isById) {
        Event event = isById ? searchEventById(identifier) : searchEventByName(identifier);
        if (newPriority < 1 || newPriority > 10) {
            System.out.println("Error: Priority must be between 1 and 10.");
            return false; // Invalid priority
        }
        if (event != null) {
            eventQueue.remove(event); // Remove the old event
            Event amendedEvent = new Event(event.getEventId(), newEventName, newPriority, newEventDate);
            for (Volunteer volunteer : event.getVolunteers()) {
                amendedEvent.addVolunteer(volunteer); // Retain volunteers
            }
            eventQueue.enqueue(amendedEvent); // Add the amended event back to the queue
            return true;
        }
        System.out.println("Error: Event not found.");
        return false;
    }

    public boolean removeEvent(String identifier, boolean isById) {
        Event event = isById ? searchEventById(identifier) : searchEventByName(identifier);
        if (event != null) {
            eventQueue.remove(event);
            System.out.println("Event removed successfully!");
            return true;
        }
        System.out.println("Error: Event not found.");
        return false;
    }

    public void listAllEvents() {
        if (eventQueue.isEmpty()) {
            System.out.println("No events available.");
        } else {
            System.out.println("All Events in Queue:");
            int index = 1;
            for (Event event : eventQueue) {
                System.out.println("Event" + index + ":");
                System.out.println(event);
                System.out.println("----------------------------------");
                index++;
            }
        }
    }

    public void processNextEvent() {
        if (eventQueue.isEmpty()) {
            System.out.println("No events to process.");
            return;
        }
        Event nextEvent = eventQueue.dequeue();
        if (nextEvent != null) {
            System.out.println("Processing Event: " + nextEvent);
        }
    }

    public void generateSummaryReport() {
        Scanner scanner = new Scanner(System.in);

        // Present user with report options
        System.out.println("=================================");
        System.out.println("         SUMMARY  REPORT         ");
        System.out.println("=================================");
        System.out.println("1. Events by Priority");
        System.out.println("2. Top 5 Events by Priority");
        System.out.print("Choose a report type: ");
        int choice = scanner.nextInt();

        switch (choice) {
            case 1:
                // Report 1: Events by priority
                generatePriorityReport();
                break;
            case 2:
                // Report 2: Top 5 Events by priority
                generateTop5PriorityReport();
                break;
            default:
                System.out.println("Invalid choice.");
                break;
        }
    }

    private void generatePriorityReport() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter event priority (1 to 10): ");
        int priority = scanner.nextInt();

        if (priority < 1 || priority > 10) {
            System.out.println("Invalid priority. Please enter a number between 1 and 10.");
            return;
        }

        // Collect all events with the specified priority
        Event[] eventsArray = eventQueue.toArray();
        int count = 0;
        System.out.println("--------------------------------------");
        System.out.println("Events with priority " + priority + ":");
        System.out.println("--------------------------------------");

        for (Event event : eventsArray) {
            if (event.getPriority() == priority) {
                System.out.println(event);  // Assuming Event class has a proper toString() method
                count++;
            }
        }

        // Display total number of events with the chosen priority
        System.out.println("Total events with priority " + priority + ": " + count);
    }

    private void generateTop5PriorityReport() {
        // Convert the priority queue to an array
        Event[] eventsArray = eventQueue.toArray();

        if (eventsArray.length == 0) {
            System.out.println("No events available to display.");
            return;
        }

        // Sort the events by priority using selection sort (descending order)
        for (int i = 0; i < eventsArray.length - 1; i++) {
            int maxIndex = i;
            for (int j = i + 1; j < eventsArray.length; j++) {
                if (eventsArray[j].getPriority() > eventsArray[maxIndex].getPriority()) {
                    maxIndex = j;
                }
            }
            // Swap the events
            Event temp = eventsArray[maxIndex];
            eventsArray[maxIndex] = eventsArray[i];
            eventsArray[i] = temp;
        }

        // Display the top 5 events based on priority
        System.out.println("==============================");
        System.out.println("  Top 5 Events by Priority");
        System.out.println("==============================");

        int limit = Math.min(5, eventsArray.length);  // Ensure we don't exceed available events
        for (int i = 0; i < limit; i++) {
            System.out.println("Rank " + (i + 1) + ":");
            System.out.println(eventsArray[i]);  // Assuming the Event class has a toString() method
            System.out.println("----------------------------");
        }

        System.out.println("Displayed top " + limit + " event(s) by priority.");
    }

}
