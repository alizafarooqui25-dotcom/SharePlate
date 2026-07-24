package util;

import java.util.ArrayList;
import model.Donor;

public class DonorList {

    private ArrayList<Donor> donors;

    public DonorList() {
        donors = new ArrayList<>();
    }

    public void addDonor(Donor donor) {
        donors.add(donor);
    }

    public ArrayList<Donor> getDonors() {
        return donors;
    }

    public int getDonorCount() {
        return donors.size();
    }
}