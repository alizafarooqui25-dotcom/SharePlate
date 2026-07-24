package model;

public class NGO {

    private String name;
    private String contact;
    private String area;


    // Constructor
    public NGO(String name, String contact, String area) {

        this.name = name;
        this.contact = contact;
        this.area = area;
    }


    // Getters

    public String getName() {

        return name;
    }


    public String getContact() {

        return contact;
    }


    public String getArea() {

        return area;
    }


    // Convert object to file format

    @Override
    public String toString() {

        return name + "," + contact + "," + area;
    }
}