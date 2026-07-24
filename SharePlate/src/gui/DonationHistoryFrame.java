package gui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.BufferedReader;
import java.io.FileReader;


public class DonationHistoryFrame extends JFrame {


    JTable table;
    DefaultTableModel model;


    public DonationHistoryFrame() {


        setTitle("Donation History");

        setSize(600,400);

        setLocationRelativeTo(null);



        model = new DefaultTableModel();


        model.addColumn("Donor Name");
        model.addColumn("Food Name");
        model.addColumn("Quantity");
        model.addColumn("Expiry Date");



        table = new JTable(model);



        loadHistory();



        add(new JScrollPane(table),
                BorderLayout.CENTER);



        setVisible(true);

    }



    private void loadHistory() {


        try {


            BufferedReader br =
                    new BufferedReader(
                    new FileReader(
                    "data/food.txt"));



            String line;



            while((line = br.readLine()) != null) {


                String data[] =
                        line.split(",");


                model.addRow(data);

            }


            br.close();


        }
        catch(Exception e) {


            JOptionPane.showMessageDialog(
                    this,
                    "No Donation History Found"
            );

        }

    }

}