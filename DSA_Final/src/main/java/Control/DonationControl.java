// Author: Xiao Yuan
package Control;

import Entity.Donation;
import Entity.Donor;
import ADT.*;
import java.util.Iterator;
import Data.Data;
import java.util.Scanner;
import utility.ClearScreen;

public class DonationControl {

    private QueueInterface<Donation> donationQueue;
    private DonorController donorController = new DonorController();

    public DonationControl(int capacity) {
        this.donationQueue = Data.donationQueue;
        if (this.donationQueue == null) {
            this.donationQueue = new ArrayQueue<>(capacity);
        }
    }

    public Donation addDonation(Donor donor, String itemName, String category, String quantity) {
        String donationID = Donation.generateNextID();
        Donation donation = new Donation(donationID, itemName, category, quantity, donor);

        // Add to the central donation control (queue, list, etc.)
        donationQueue.enqueue(donation);

        return donation; // Return the created donation
    }

    public void addDonorToDonation(Donor donor) {
        Donation tempDonation = new Donation("", "", "", "", donor);
        donationQueue.enqueue(tempDonation);
    }

    public void removeTempDonation(String donorID) {
        QueueInterface<Donation> tempQueue = new ArrayQueue<>(donationQueue.size());
        boolean tempDonationFound = false;

        while (!donationQueue.isEmpty()) {
            Donation currentDonation = donationQueue.dequeue();

            if (currentDonation.getDonor().getDonorID().equals(donorID) && 
                    currentDonation.getDonationID().isEmpty()) {
                tempDonationFound = true;
            } else {
                tempQueue.enqueue(currentDonation);
            }
        }

        while (!tempQueue.isEmpty()) {
            donationQueue.enqueue(tempQueue.dequeue());
        }

        if (!tempDonationFound) {
            System.out.println("No temporary donation found for donor ID: " + donorID);
        }
    }

    public Donor findDonorInQueue(String donorID) {
        for (int i = 0; i < donationQueue.size(); i++) {
            Donation donation = donationQueue.dequeue();
            if (donation.getDonor() != null && donation.getDonor().getDonorID().equals(donorID)) {
                donationQueue.enqueue(donation);
                return donation.getDonor();
            }
            donationQueue.enqueue(donation);
        }
        return null;
    }

    public void removeDonation(String donationID) {
        int queueSize = donationQueue.size();
        Donation toRemove = null;
        ArrayQueue<Donation> tempQueue = new ArrayQueue<>(queueSize);

        while (!donationQueue.isEmpty()) {
            Donation currentDonation = donationQueue.dequeue();
            if (currentDonation.getDonationID().equals(donationID)) {
                toRemove = currentDonation;
            } else {
                tempQueue.enqueue(currentDonation);
            }
        }

        while (!tempQueue.isEmpty()) {
            donationQueue.enqueue(tempQueue.dequeue());
        }

        donorController.removeDonationFromDonor(donationID);
    }

    public Donation searchDonation(String donationID) {
        Iterator<Donation> iterator = donationQueue.getIterator();
        while (iterator.hasNext()) {
            Donation donation = iterator.next();
            if (donation.getDonationID().equals(donationID)) {
                return donation;
            }
        }
        return null;
    }

    public void removeDonor(String donorID) {
        Iterator<Donation> iterator = donationQueue.getIterator();
        while (iterator.hasNext()) {
            Donation donation = iterator.next();
            if (donation.getDonor() != null && donation.getDonor().getDonorID().equals(donorID)) {
                donation.setDonor(null);
            }
        }
    }

    public void amendDonation(String donationID, Donation updatedDonation) {
        Donation existingDonation = searchDonation(donationID);
        if (existingDonation != null) {
            boolean success = donationQueue.update(existingDonation, updatedDonation);
            if (success) {
                System.out.println("Donation updated successfully.");
            } else {
                System.out.println("Failed to update donation.");
            }
        } else {
            System.out.println("Donation not found. Cannot amend.");
        }
    }

    public Donation[] listDonationsByDonor(String donorID) {
        int count = 0;

        Iterator<Donation> iterator = donationQueue.getIterator();
        while (iterator.hasNext()) {
            Donation donation = iterator.next();
            if (donation.getDonor() != null && donation.getDonor().getDonorID().equals(donorID)) {
                count++;
            }
        }

        if (count == 0) {
            return new Donation[0];
        }

        Donation[] donationsByDonor = new Donation[count];
        int index = 0;

        iterator = donationQueue.getIterator();
        while (iterator.hasNext()) {
            Donation donation = iterator.next();
            if (donation.getDonor() != null && donation.getDonor().getDonorID().equals(donorID)) {
                donationsByDonor[index++] = donation;
            }
        }
        bubbleSortByDonationID(donationsByDonor);

        return donationsByDonor;
    }

    public void filterDonations(String category, String itemName) {
        Iterator<Donation> iterator = donationQueue.getIterator();
        boolean found = false;

        System.out.printf("%-15s %-25s %-20s %-10s %n",
                "Donation ID", "Item Name", "Category", "Quantity");
        System.out.println("--------------  ------------------------  -------------------  ---------");

        while (iterator.hasNext()) {
            Donation donation = iterator.next();

            if ((category == null || donation.getCategory().equalsIgnoreCase(category))
                    && (itemName == null || donation.getItemName().equalsIgnoreCase(itemName))) {
                System.out.printf("%-15s %-25s %-20s %-10s%n",
                        donation.getDonationID(),
                        donation.getItemName(),
                        donation.getCategory(),
                        donation.getQuantity());
                found = true;
            }
        }

        if (!found) {
            System.out.println("No donation found.");
        }
    }

    public void listAllDonations(boolean shouldClearScreen) {
        if (donationQueue.isEmpty()) {
            System.out.println("No donations available to list.");
            if (shouldClearScreen) {
                ClearScreen.clearScreen();
            }
            return;
        }

        Donation[] donations = new Donation[donationQueue.size()];
        Iterator<Donation> iterator = donationQueue.getIterator();
        int index = 0;

        while (iterator.hasNext()) {
            donations[index++] = iterator.next();
        }

        bubbleSortByDonationID(donations);

        System.out.printf("%-15s %-25s %-20s %-10s %n",
                "Donation ID", "Item Name", "Category", "Quantity");
        System.out.println("--------------  ------------------------  -------------------  ---------");

        for (Donation donation : donations) {
            System.out.printf("%-15s %-25s %-20s %-10s%n",
                    donation.getDonationID(),
                    donation.getItemName(),
                    donation.getCategory(),
                    donation.getQuantity());
        }

        if (shouldClearScreen) {
            ClearScreen.clearScreen();
        }
    }

    private void bubbleSortByDonationID(Donation[] donations) {
        int n = donations.length;
        boolean swapped;
        for (int i = 0; i < n - 1; i++) {
            swapped = false;
            for (int j = 0; j < n - i - 1; j++) {
                if (donations[j].getDonationID().compareTo(donations[j + 1].getDonationID()) > 0) {
                    Donation temp = donations[j];
                    donations[j] = donations[j + 1];
                    donations[j + 1] = temp;
                    swapped = true;
                }
            }

            if (!swapped) {
                break;
            }
        }
    }

    public Donation addDonationToDonee() {
        Scanner input = new Scanner(System.in);
        Iterator<Donation> iterator = donationQueue.getIterator();
        int queueSize = donationQueue.size();
        System.out.println("Total donations: " + queueSize);

        if (!iterator.hasNext()) {
            System.out.println("No donation available");
            return null;
        }

        // Array to store donations for selection
        Donation[] donationArray = new Donation[queueSize];
        int index = 0;

        // Display all donations
        System.out.println("List of all donations:");
        System.out.printf("%-5s %-15s %-25s %-20s %-10s %n", 
                "No.", "Donation ID", "Item Name", "Category", "Quantity");

        // Populate the array and print each donation
        while (iterator.hasNext()) {
            Donation donation = iterator.next();

            // Check if the donation has a donee
            if (donation.getDonee() == null) {  // Only display donations with no donee
                donationArray[index] = donation; // Store available donation in the array
                System.out.printf("%-5d %-15s %-25s %-20s %-10s %n",
                        (index + 1), // Display number (1-based index)
                        donation.getDonationID(),
                        donation.getItemName(),
                        donation.getCategory(),
                        donation.getQuantity());
                index++;
            }
        }

        // If no donations were available, exit the function
        if (index == 0) {
            System.out.println("No available donations to select.");
            return null; // Exit the function early
        }
     

        // Ask the user to select a donation
        System.out.print("Please select a donation by number (1-" + index + "):"); // Adjust to 'index'
        int selectedIndex = -1;
        while (selectedIndex < 0 || selectedIndex >= index) {  // Adjust the loop to use 'index'
            try {
                selectedIndex = Integer.parseInt(input.nextLine().trim()) - 1;  // Convert to 0-based index
                if (selectedIndex < 0 || selectedIndex >= index) {  // Adjust to use 'index'
                    System.out.println("Invalid selection. Please choose between 1 and " + index + ".");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a correct number:");
            }
        }

        // Retrieve the selected donation
        Donation selectedDonation = donationArray[selectedIndex];
        System.out.println("\nSelected Donation Details:");
        System.out.printf("Donation ID: %s%nItem Name: %s%nCategory: %s%nQuantity: %s%n",
                selectedDonation.getDonationID(),
                selectedDonation.getItemName(),
                selectedDonation.getCategory(),
                selectedDonation.getQuantity());

        return selectedDonation;
    }

    public QueueInterface<Donation> getDonationQueue() {
        return this.donationQueue;
    }

    public Iterator<Donation> getDonationQueueIterator() {
        return donationQueue.getIterator();
    }
}
