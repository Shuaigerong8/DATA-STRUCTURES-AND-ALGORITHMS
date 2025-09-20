/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Entity;

import Entity.Event;



public class Volunteer {
    private int id;
    private String name;
    private String email;
    private int age;
    private String address;
    private String phoneNumber;
    private String gender;
    private Event[] events;
    private int eventCount;

    private static final int INITIAL_CAPACITY = 5;
    
    public Volunteer(int id, String name, String email, int age, String address, String phoneNumber, String gender) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.age = age;
        this.address = address;
        this.phoneNumber = phoneNumber;
        this.gender = gender;
        this.events = new Event[INITIAL_CAPACITY];
        this.eventCount = 0;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }
    
    public void addEvent(Event event) {
        if (eventCount == events.length) {
            expandEventCapacity();
        }
        events[eventCount++] = event;
    }
    
    public void removeEvent(int index) {
    if (index >= 0 && index < eventCount) {
        // Shift elements to the left to remove the event
        for (int i = index; i < eventCount - 1; i++) {
            events[i] = events[i + 1];
        }
        events[--eventCount] = null;  // Clear the last element to avoid memory leaks
    } else {
        throw new IndexOutOfBoundsException("Invalid index for event removal");
    }
}


    private void expandEventCapacity() {
        Event[] newEvents = new Event[events.length * 2];
        System.arraycopy(events, 0, newEvents, 0, events.length);
        events = newEvents;
    }

    public Event[] getEvents() {
        Event[] currentEvents = new Event[eventCount];
        System.arraycopy(events, 0, currentEvents, 0, eventCount);
        return currentEvents;
    }

    // Getter和Setter方法
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public int getAge() {
        return age;
    }

    public String getAddress() {
        return address;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    @Override
    
    public String toString() {
        return String.format("| %-12s | %-12s | %-20s | %-5s | %-45s | %-15s | %-6s |",
                id, name, email, age, address, phoneNumber, gender);
    }

}
