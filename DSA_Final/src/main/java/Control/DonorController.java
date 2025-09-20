/**
 *
 * @author Lee Xiao Syuen
 */
package Control;

import ADT.ListInterface;
import ADT.ArrayQueue;
import ADT.DictionaryInterface;
import ADT.HashMap;
import ADT.LinkedList;
import ADT.QueueInterface;
import Data.Data;
import Entity.Donor;
import Entity.Donation;
import java.util.Iterator;

public class DonorController {

    private ListInterface<Donor> donorList;
    private DictionaryInterface<String, Donor> donorMap;
    private int donorCounter = 6; 

    public DonorController() {
        this.donorList = Data.donorList; 
        this.donorMap = new HashMap<>();
        initializeDonorMap(); 
    }

    private void initializeDonorMap() {
        for (Donor donor : donorList) {
            donorMap.put(donor.getDonorID(), donor);
        }
    }

    public void addDonor(Donor donor) {
        if (isValidDonor(donor)) {
            donorList.add(donor);  // Add donor to LinkedList
            donorMap.put(donor.getDonorID(), donor);  // Add donor to HashMap
        } else {
            System.out.println("Invalid donor details. Donor not added.");
        }
    }

    public void addDonation(String donorID, Donation donation) {
        Donor donor = donorMap.get(donorID);
        if (donor != null) {
            donor.addDonation(donation);  
        } else {
            System.out.println("Donor not found");
        }
    }

    public boolean updateDonation(Donor donor, Donation oldDonation, 
            Donation newDonation) {
        return donor.updateDonation(oldDonation, newDonation);
    }

    public ListInterface<Donor> getAllDonors() {
        ListInterface<Donor> donors = new LinkedList<>();

        for (Donor donor : donorList) {
            donors.add(donor);  
        }

        return donors;
    }

    public Donor searchDonor(String donorID) {
        return donorMap.get(donorID);
    }

    public boolean removeDonor(String donorID) {
        Donor donor = donorMap.get(donorID);
        if (donor == null) {
            System.out.println("Donor with ID " + donorID + " does not exist.");
            return false;
        }
        donorList.remove(donor);
        donorMap.remove(donorID);
        return true;
    }

    public Donor getDonor(String donorID) {
        return donorMap.get(donorID);
    }

    public QueueInterface<Donation> getDonationsByDonor(String donorID) {
        Donor donor = donorMap.get(donorID);
        if (donor != null) {
            return donor.getDonations();
        }
        return new ArrayQueue<>(); // Return empty ArrayQueue if donor not found
    }

    private String generateDonorID() {
        return String.format("D%04d", donorCounter++);
    }

    public String getDonorID() {
        return generateDonorID();
    }

    public boolean isValidDonor(Donor donor) {
        return isValidName(donor.getName())
                && isValidGender(donor.getGender())
                && isValidType(donor.getType())
                && isValidCategory(donor.getCategory())
                && isValidEmail(donor.getEmail())
                && isValidPhoneNumber(donor.getPhoneNumber());
    }

    public boolean isValidName(String name) {
        return name != null && !name.trim().isEmpty();
    }

    public boolean isValidGender(String gender) {
        return gender.equalsIgnoreCase("f") || gender.equalsIgnoreCase("m");
    }

    public boolean isValidType(String type) {
        return type.equalsIgnoreCase("government") || 
               type.equalsIgnoreCase("private") ||
               type.equalsIgnoreCase("public");
    }

    public boolean isValidCategory(String category) {
        return category.equalsIgnoreCase("organization") || 
               category.equalsIgnoreCase("individual");
    }

    public boolean isValidEmail(String email) {
        String emailRegex = "^[\\w-\\.]+@([\\w-]+\\.)+[\\w-]{2,4}$";
        return email.matches(emailRegex);
    }

    public boolean isValidPhoneNumber(String phoneNumber) {
        String phoneRegex = "\\d{10,15}";
        return phoneNumber.matches(phoneRegex);
    }

    public void listAllDonors() {
        donorList.sort((donor1, donor2) -> donor1.getDonorID().
                compareTo(donor2.getDonorID()));
        for (Donor donor : donorList) {
          System.out.printf("%-15s %-25s %-15s %-15s %-20s %-30s %-30s %-15s%n",
                    donor.getDonorID(),
                    donor.getName(),
                    donor.getGender(),
                    donor.getType(),
                    donor.getCategory(),
                    donor.getAddress(),
                    donor.getEmail(),
                    donor.getPhoneNumber());
        }
    }

    public void filterDonors(String type, String category, String gender) {
        Iterator<Donor> iterator = donorList.iterator();
        boolean found = false;

        while (iterator.hasNext()) {
            Donor donor = iterator.next();
            if ((type == null || donor.getType().equalsIgnoreCase(type))
                    && (category == null ||
                    donor.getCategory().equalsIgnoreCase(category))
                    && (gender == null ||
                    donor.getGender().equalsIgnoreCase(gender))) {
                
          System.out.printf("%-15s %-25s %-15s %-15s %-20s %-30s %-30s %-15s%n",
                        donor.getDonorID(),
                        donor.getName(),
                        donor.getGender(),
                        donor.getType(),
                        donor.getCategory(),
                        donor.getAddress(),
                        donor.getEmail(),
                        donor.getPhoneNumber());
                found = true;
            }
        }

        if (!found) {
            System.out.println("No donors found.");
        }
    }

    public void updateDonor(String donorID, String newName, String newGender, 
            String newType, String newCategory, String newAddress, 
            String newEmail, String newPhoneNumber) {
        Donor donor = donorMap.get(donorID);
        if (donor != null) {
            donor.setName(newName != null && !newName.isEmpty() ? 
                    newName : donor.getName());
            donor.setGender(newGender != null && !newGender.isEmpty() ?
                    newGender : donor.getGender());
            donor.setType(newType != null && !newType.isEmpty() ? 
                    newType : donor.getType());
            donor.setCategory(newCategory != null && !newCategory.isEmpty() ? 
                    newCategory : donor.getCategory());
            donor.setAddress(newAddress != null && !newAddress.isEmpty() ?
                    newAddress : donor.getAddress());
            donor.setEmail(newEmail != null && !newEmail.isEmpty() ? 
                    newEmail : donor.getEmail());
            donor.setPhoneNumber(newPhoneNumber != null &&
                    !newPhoneNumber.isEmpty() ? 
                    newPhoneNumber : donor.getPhoneNumber());
        } else {
            System.out.println("Donor ID not found: " + donorID);
        }
    }

    public boolean removeDonationFromDonor(String donationID) {
        boolean donationRemoved = false;

        for (Donor donor : donorList) {
            if (donor.removeDonation(donationID)) {
                donationRemoved = true;
                break;
            }
        }

        return donationRemoved;
    }

    public void listDonorsWithAllDonations() {
        donorList.sort((donor1, donor2) -> donor1.getDonorID().
                compareTo(donor2.getDonorID()));

        Iterator<Donor> iterator = donorList.iterator();

        System.out.printf("%-15s %-25s %-15s%n", "Donor ID", "Name", 
                "Donations");
        System.out.println("--------------------------------------------------"
                + "------------");

        while (iterator.hasNext()) {
            Donor donor = iterator.next();
            System.out.printf("%-15s %-25s%n", donor.getDonorID(),
                    donor.getName());

            QueueInterface<Donation> donations = donor.getDonations();
            if (donations.isEmpty()) {
                System.out.println("    No donations found.");
            } else {
                System.out.printf("    %-15s %-25s %-20s %-10s%n", "Donation ID"
                        , "Item Name", "Category", "Quantity");
                System.out.println("    --------------  -----------------------"
                        + "-  -------------------  ---------");

                for (int i = 0; i < donations.size(); i++) {
                    Donation donation = donations.getElementAt(i);
                    System.out.printf("    %-15s %-25s %-20s %-10s%n",
                            donation.getDonationID(),
                            donation.getItemName(),
                            donation.getCategory(),
                            donation.getQuantity());
                }
            }
            System.out.println();
        }
    }

    public void listDonorsByType(String type) {
        Iterator<Donor> iterator = donorList.iterator(); // Assuming donorList holds your donors
        boolean found = false;

        while (iterator.hasNext()) {
            Donor donor = iterator.next();
            if (donor.getType().equalsIgnoreCase(type)) {
                System.out.printf("%-10s %-20s%n", donor.getDonorID(), 
                        donor.getName());
                found = true;
            }
        }

        if (!found) {
            System.out.println("No " + type + " donors found.");
        }
    }

}
