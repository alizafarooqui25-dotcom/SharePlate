package model;

import interfaces.Donatable;

public class Donor extends Person implements Donatable {

    private String area;
    private String donorType;

    public Donor(
            String name,
            String contact,
            String area,
            String donorType) {

        super(name, contact);

        this.area = area;
        this.donorType = donorType;
    }

    public String getArea() {

        return area;
    }

    public String getDonorType() {

        return donorType;
    }

    @Override
    public void displayRole() {

        System.out.println(
                getName() + " is a food donor."
        );
    }

    @Override
    public void donateFood() {

        System.out.println(
                getName() + " is donating food."
        );
    }

    @Override
    public String toString() {

        return name + "," +
               contact + "," +
               area + "," +
               donorType;
    }
}