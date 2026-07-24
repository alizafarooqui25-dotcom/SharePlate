package model;

public class FoodRequest {

    private String ngoName;
    private String foodName;
    private String quantity;


    // Constructor
    public FoodRequest(String ngoName, String foodName, String quantity) {

        this.ngoName = ngoName;
        this.foodName = foodName;
        this.quantity = quantity;
    }


    // Getters

    public String getNgoName() {

        return ngoName;
    }


    public String getFoodName() {

        return foodName;
    }


    public String getQuantity() {

        return quantity;
    }


    @Override
    public String toString() {

        return ngoName + "," 
                + foodName + "," 
                + quantity;
    }
}