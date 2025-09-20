package Data;

import ADT.*;
import Entity.*;

public class Data {
    public static ListInterface<Donor> donorList = donorData();
    public static QueueInterface<Donation> donationQueue = donationData(donorList);
    public static EventPriorityQueue eventQueue = eventData();
    
//=======================================Donor Data==============================================================    
public static ListInterface<Donor> donorData() {
    ListInterface<Donor> donorList = new LinkedList<>();
    
    // Sample Donor objects (without donations yet)
    Donor donor1 = new Donor("D0001", "Rou Min", "f", "Private", "Individual", "12,jalan setapak 1/2", "rm@gmail.com", "0177711036");
    Donor donor2 = new Donor("D0002", "Wen Rui", "m", "Public", "Organization", "block b-22-11,pv9", "wr@hotmail.com", "0124567891");
    Donor donor3 = new Donor("D0003", "Nelson", "m", "Government", "Individual", "block a-29-15,pv9", "nelson@gmail.com", "0182123464");
    Donor donor4 = new Donor("D0004", "Xiao Yuan", "f", "Public", "Organization", "block c-16-05,vista2", "xy@gmail.com", "0172134524");
    Donor donor5 = new Donor("D0005", "Xiao Syuen", "f", "Private", "Individual", "block b-27-13a,pv9", "xs@gmail.com", "0162252457");

    // Add donors to the donorList
    donorList.add(donor1);
    donorList.add(donor2);
    donorList.add(donor3);
    donorList.add(donor4);
    donorList.add(donor5);

    return donorList;
}


//=============================================Donation Data=========================================================
public static QueueInterface<Donation> donationData(ListInterface<Donor> donorList){
    QueueInterface<Donation> donationQueue = new ArrayQueue<>();

    Donor donor1 = donorList.get(0);
    Donor donor2 = donorList.get(1);
    Donor donor3 = donorList.get(2);
    Donor donor4 = donorList.get(3);
    Donor donor5 = donorList.get(4);
    
  // Create donations with corresponding donors
    Donation donation1 = new Donation("N001", "NoteBook", "Stationery", "10", donor1);
    Donation donation2 = new Donation("N002", "Dress", "Clothing", "5", donor1);
    Donation donation3 = new Donation("N003", "Story Book", "Stationery", "15", donor2);
    Donation donation4 = new Donation("N004", "Oatmeal", "Food", "20", donor3);
    Donation donation5 = new Donation("N005", "Money", "Money", "200", donor4);
    Donation donation6 = new Donation("N006", "Color Pen", "Stationery", "100", donor4);
    Donation donation7 = new Donation("N007", "Rice", "Food", "50", donor4);
    Donation donation8 = new Donation("N008", "Cookies", "Food", "20", donor5);
    Donation donation9 = new Donation("N009", "Hoodies", "Clothing", "10", donor5);
    Donation donation10 = new Donation("N010", "Jacket", "Clothing", "10", donor5);
    Donation donation11 = new Donation("N011", "Pencil", "Stationery", "50", donor5);
    Donation donation12 = new Donation("N012", "Story Book", "Stationery","20",donor5);

    // Enqueue donations
    donationQueue.enqueue(donation1);
    donationQueue.enqueue(donation2);
    donationQueue.enqueue(donation3);
    donationQueue.enqueue(donation4);
    donationQueue.enqueue(donation5);
    donationQueue.enqueue(donation6);
    donationQueue.enqueue(donation7);
    donationQueue.enqueue(donation8);
    donationQueue.enqueue(donation9);
    donationQueue.enqueue(donation10);
    donationQueue.enqueue(donation11);
    donationQueue.enqueue(donation12);
    
    // Add donations to corresponding donors
    donor1.addDonation(donation1);
    donor1.addDonation(donation2);
    donor2.addDonation(donation3);
    donor3.addDonation(donation4);
    donor4.addDonation(donation5);
    donor4.addDonation(donation6);
    donor4.addDonation(donation7);
    donor5.addDonation(donation8);
    donor5.addDonation(donation9);
    donor5.addDonation(donation10);
    donor5.addDonation(donation11);
    donor5.addDonation(donation12);
    
    
    return donationQueue;
}

//=============================================Link Donations to Donors==============================================
public static void linkDonationsToDonors() {
    // Get donations from the queue and assign them to corresponding donors
    while (!donationQueue.isEmpty()) {
        Donation donation = donationQueue.dequeue();
        String donorID = donation.getDonor().getDonorID();

        // Find the corresponding donor in the donorList
        for (int i = 0; i < donorList.size(); i++) {
            Donor donor = donorList.get(i);
            if (donor.getDonorID().equals(donorID)) {
                donor.addDonation(donation); // Add the donation to the donor's DynamicArray
                break;
            }
        }
    }
}

//=============================================Event Data=========================================================
 public static EventPriorityQueue eventData() {
        EventPriorityQueue eventQueue = new EventPriorityQueue();

        // Create sample events
        Event event1 = new Event("E001", "Charity Walk", 3, "2024-09-15");
        Event event2 = new Event("E002", "Food Drive", 1, "2024-09-20");
        Event event3 = new Event("E003", "Health Checkup Camp", 2, "2024-09-25");
        Event event4 = new Event("E004", "Blood Donation Camp", 5, "2024-10-01");
        Event event5 = new Event("E005", "Clothing Drive", 4, "2024-10-10");

        // Add events to the queue
        eventQueue.enqueue(event1);
        eventQueue.enqueue(event2);
        eventQueue.enqueue(event3);
        eventQueue.enqueue(event4);
        eventQueue.enqueue(event5);

        return eventQueue;
    }
    public EventPriorityQueue getEventQueue() {
        return eventQueue;
    }
    
}
