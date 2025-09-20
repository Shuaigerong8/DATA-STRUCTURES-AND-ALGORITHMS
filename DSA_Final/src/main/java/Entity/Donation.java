
// Author: Xiao Yuan

package Entity;

public class Donation {
    private static int idCounter = 13;
    private String donationID;
    private String itemName;
    private String category;
    private String quantity;
    private Donor donor;
    private Donee donee;

    public Donation(String donationID, String itemName, String category, String quantity, Donor donor, Donee donee) {
        this.donationID = donationID;
        this.itemName = itemName;
        this.category = category;
        this.quantity = quantity;
        this.donor = donor;
        this.donee = donee;
    }
    

    public Donee getDonee() {
        return donee;
    }

    public void setDonee(Donee donee) {
        this.donee = donee;
    }

    public Donation(String donationID, String itemName, String category, String quantity) {
        this.donationID = donationID;
        this.itemName = itemName;
        this.category = category;
        this.quantity = quantity;
    }
    
    public Donation(String donationID, String itemName, String category, String quantity, Donor donor) {
        this.donationID = donationID;
        this.itemName = itemName;
        this.category = category;
        this.quantity = quantity;
        this.donor = donor;
    }
    
    public static String generateNextID() {
        return String.format("N%03d", idCounter++); 
    }

    // Getters and setters
    public String getDonationID() { return donationID; }
    public void setDationID(String donationID) { this.donationID = donationID; }
    public String getItemName() { return itemName; }
    public void setItemName(String itemName) { this.itemName = itemName; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public String getQuantity() { return quantity; }
    public void setQuantity(String quantity) { this.quantity = quantity; }
    public Donor getDonor() { return donor; } 
    public void setDonor(Donor donor) { this.donor = donor; }
    

    @Override
    public String toString() {
        return String.format("%-15s %-25s %-20s %-10s ", 
                donationID, itemName, category, quantity);
    }
}
