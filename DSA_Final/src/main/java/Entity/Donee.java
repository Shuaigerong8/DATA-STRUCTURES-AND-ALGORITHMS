/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Entity;

/**
 *
 * @author roumin
 */
import Entity.Donation;
import ADT.ArrayStack;
import java.util.Objects;


public class Donee {
    private String id;
    private String name;
    private String phoneNo;
    private String type; // Individual, Organisation, Family
    private double monthlyIncome;
    private String address;
    private ArrayStack<Donation> donations;

    public Donee() {
    }

    
    public Donee(String id, String name, String phoneNo, String type, double monthlyIncome, String address) {
        this.id = id;
        this.name = name;
        this.phoneNo = phoneNo;
        this.type = type;
        this.monthlyIncome = monthlyIncome;
        this.address = address;
        this.donations = new ArrayStack<>();
    }

    // Getters and setters

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhoneNo() {
        return phoneNo;
    }

    public void setPhoneNo(String phoneNo) {
        this.phoneNo = phoneNo;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }


    public double getMonthlyIncome() {
        return monthlyIncome;
    }

    public void setMonthlyIncome(double monthlyIncome) {
        this.monthlyIncome = monthlyIncome;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }


    public ArrayStack<Donation> getDonations() {
        return donations;
    }

    public void addDonation(Donation donation) {
        donations.push(donation);
    }

    public void listDonations() {
        donations.listAll(); // Print all donations in the stack
    }
  // Method to check if a donation is already added
    public boolean hasDonation(String donationID) {
        ArrayStack<Donation> tempStack = new ArrayStack<>(); // Temporary stack to hold donations
        boolean found = false;

        // Search through the stack for the donation by donationId
        while (!donations.isEmpty()) {
            Donation currentDonation = donations.pop(); // Pop the top donation

            // Check if this donation matches the donationID
            if (currentDonation.getDonationID().equals(donationID)) {
                found = true;  // Donation ID already exists
            }

            // Push the current donation to the temp stack to preserve the order
            tempStack.push(currentDonation);
        }

        // After processing, move all elements back from the temp stack to the original stack
        while (!tempStack.isEmpty()) {
            donations.push(tempStack.pop());
        }

        return found;  // Return whether the donation was found
    }


@Override
public String toString() {
    StringBuilder result = new StringBuilder();

    if (donations == null || donations.isEmpty()) {
        // No donations, so we append "null" as a placeholder
        result.append(String.format("%-15s %-25s %-20s %-20s %-10s", id, name, phoneNo, type, "null"));
    } else {
        boolean firstDonation = true; // Flag to check if it's the first donation for a donee

        for (Donation donation : donations) {
            // Check for null Donation ID
            String donationID = donation.getDonationID();
            if (donationID == null) {
                donationID = "null";  // If donation ID is null, display "null"
            }

            if (firstDonation) {
                // For the first donation, display donee's ID, name, phoneNo and donationID
                result.append(String.format("%-15s %-25s %-20s %-20s %-10s\n", id, name, phoneNo,type, donationID));
                firstDonation = false; // After the first donation, no need to show donee info
            } else {
                // For subsequent donations, only display the donationID in a new line
                result.append(String.format("%-15s %-25s %-20s %-20s %-10s", "", "", "","", donationID));
            }
        }
    }

    return result.toString(); // Return the complete formatted string
}




}




