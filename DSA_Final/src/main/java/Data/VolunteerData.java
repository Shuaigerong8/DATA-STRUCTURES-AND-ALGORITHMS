/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Data;

/**
 *
 * @author ChongYM
 */
import Control.VolunteerManager;
import Entity.Volunteer;

public class VolunteerData {

    private VolunteerManager volunteerManager;

    public VolunteerData(VolunteerManager volunteerManager) {
        this.volunteerManager = volunteerManager;
    }

    public void generateVolunteerData() {
        String[] names = {"John", "Emily", "Michael", "Sarah", "David", "Anna", "James", "Laura", "Robert", "Sophia", 
                          "William", "Olivia", "Alexander", "Emma", "Daniel", "Isabella", "Joshua", "Mia", "Ethan", "Charlotte"};
        String[] emails = {"john@example.com", "emily@example.com", "michael@example.com", "sarah@example.com", 
                           "david@example.com", "anna@example.com", "james@example.com", "laura@example.com", 
                           "robert@example.com", "sophia@example.com", "william@example.com", "olivia@example.com", 
                           "alexander@example.com", "emma@example.com", "daniel@example.com", "isabella@example.com", 
                           "joshua@example.com", "mia@example.com", "ethan@example.com", "charlotte@example.com"};
        String[] addresses = {"123 Main St", "456 Oak St", "789 Pine St", "101 Maple Ave", "202 Birch Ave", "303 Elm St", 
                              "404 Cedar St", "505 Spruce St", "606 Walnut St", "707 Chestnut St", "808 Cypress St", 
                              "909 Redwood St", "1010 Dogwood St", "1111 Hickory St", "1212 Magnolia St", "1313 Palm St", 
                              "1414 Fir St", "1515 Willow St", "1616 Ash St", "1717 Aspen St"};
        String[] phoneNumbers = {"123-456-7890", "234-567-8901", "345-678-9012", "456-789-0123", "567-890-1234", 
                                 "678-901-2345", "789-012-3456", "890-123-4567", "901-234-5678", "012-345-6789", 
                                 "123-456-7800", "234-567-8902", "345-678-9013", "456-789-0124", "567-890-1235", 
                                 "678-901-2346", "789-012-3457", "890-123-4568", "901-234-5679", "012-345-6790"};
        String[] genders = {"Male", "Female", "Male", "Female", "Male", "Female", "Male", "Female", "Male", "Female",
                            "Male", "Female", "Male", "Female", "Male", "Female", "Male", "Female", "Male", "Female"};

        for (int i = 0; i < 20; i++) {
            Volunteer volunteer = new Volunteer(i + 1, names[i], emails[i], 20 + (i % 10), addresses[i], phoneNumbers[i], genders[i]);
            volunteerManager.addVolunteer(volunteer);
        }
    }
}
