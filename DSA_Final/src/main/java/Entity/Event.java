package Entity;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/*
 *
 * @author NelsonTay
 *
 */

public class Event implements Comparable<Event> {

    private String eventId;
    private String eventName;
    private int priority;
    private String eventDate;
    private Volunteer[] volunteers;
    private int volunteerCount;

    private static final int INITIAL_CAPACITY = 10;

    public Event(String eventId, String eventName, int priority, String eventDate) {
        this.eventId = eventId;
        this.eventName = eventName;
        this.priority = priority;
        this.eventDate = eventDate;
        this.volunteers = new Volunteer[INITIAL_CAPACITY];
        this.volunteerCount = 0;
    }

    public void addVolunteer(Volunteer volunteer) {
        if (volunteerCount == volunteers.length) {
            expandVolunteerCapacity();
        }
        volunteers[volunteerCount++] = volunteer;
    }

    private void expandVolunteerCapacity() {
        Volunteer[] newVolunteers = new Volunteer[volunteers.length * 2];
        System.arraycopy(volunteers, 0, newVolunteers, 0, volunteers.length);
        volunteers = newVolunteers;
    }

    public Volunteer[] getVolunteers() {
        Volunteer[] currentVolunteers = new Volunteer[volunteerCount];
        System.arraycopy(volunteers, 0, currentVolunteers, 0, volunteerCount);
        return currentVolunteers;
    }

    public String getEventId() {
        return eventId;
    }

    public String getEventName() {
        return eventName;
    }

    public int getPriority() {
        return priority;
    }

    public String getEventDate() {
        return eventDate;
    }


    @Override
    public int compareTo(Event other) {
        return Integer.compare(other.priority, this.priority); // Higher priority comes first
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Event event = (Event) obj;
        return eventId.equals(event.eventId);
    }

    @Override
    public String toString() {
        return "Event ID: " + eventId + "\nName: " + eventName + "\nPriority: " + priority + "\nDate: " + eventDate + "\n";
    }
}