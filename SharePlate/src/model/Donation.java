package model;

public class Donation {

    private String donorName;
    private String foodName;
    private String quantity;
    private String expiryDate;

    public Donation(
            String donorName,
            String foodName,
            String quantity,
            String expiryDate) {

        this.donorName = donorName;
        this.foodName = foodName;
        this.quantity = quantity;
        this.expiryDate = expiryDate;
    }

    public String getDonorName() {
        return donorName;
    }

    public String getFoodName() {
        return foodName;
    }

    public String getQuantity() {
        return quantity;
    }

    public String getExpiryDate() {
        return expiryDate;
    }

    @Override
    public String toString() {

        return donorName + "," +
               foodName + "," +
               quantity + "," +
               expiryDate;
    }
}