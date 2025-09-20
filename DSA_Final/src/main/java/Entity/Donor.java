/**
 *
 * @author Lee Xiao Syuen
 */
package Entity;

import ADT.QueueInterface;
import ADT.ArrayQueue;

public class Donor {

    private String donorID;
    private String name;
    private String gender;
    private String type;
    private String category;
    private String address;
    private String email;
    private String phoneNumber;
    private QueueInterface<Donation> donations;

    public Donor(String donorID, String name, String gender, String type, 
            String category, String address, String email, String phoneNumber) {
        this.donorID = donorID;
        this.name = name;
        this.gender = gender;
        this.type = type;
        this.category = category;
        this.address = address;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.donations = new ArrayQueue<>();  // Initialize with ArrayQueue
    }

    public String getDonorID() {
        return donorID;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public QueueInterface<Donation> getDonations() {
        return donations;
    }

    public void addDonation(Donation donation) {
        this.donations.enqueue(donation); // Add donation to ArrayQueue
    }

    public boolean removeDonation(String donationID) {
        for (int i = 0; i < donations.size(); i++) {
            if (donations.getElementAt(i).getDonationID().equals(donationID)) {

                QueueInterface<Donation> tempQueue = new ArrayQueue<>(donations.
                        getCapacity());
                while (!donations.isEmpty()) {
                    Donation item = donations.dequeue();
                    if (!item.getDonationID().equals(donationID)) {
                        tempQueue.enqueue(item);
                    }
                }
                donations = tempQueue;
                return true;
            }
        }
        return false;
    }

    public boolean updateDonation(Donation oldDonation, Donation newDonation) {
        for (int i = 0; i < donations.size(); i++) {
            Donation donation = donations.getElementAt(i);
            if (donation.equals(oldDonation)) {
                donations.update(oldDonation, newDonation);
                return true;
            }
        }
        return false;
    }

    @Override
    public String toString() {
        return String.format("Donor ID: %s, Name: %s, Email: %s", donorID, name,
                email);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Donor donor = (Donor) obj;
        return donorID.equals(donor.donorID);
    }

    @Override
    public int hashCode() {
        return donorID.hashCode();
    }
}
