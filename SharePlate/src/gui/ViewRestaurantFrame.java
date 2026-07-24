package gui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.BufferedReader;
import java.io.FileReader;


public class ViewRestaurantFrame extends JFrame {


    JTable table;
    DefaultTableModel model;


    public ViewRestaurantFrame() {


        setTitle("Registered Restaurants");

        setSize(600,400);

        setLocationRelativeTo(null);



        model = new DefaultTableModel();



        model.addColumn("Restaurant Name");
        model.addColumn("Contact");
        model.addColumn("Area");



        table = new JTable(model);



        loadRestaurants();



        add(new JScrollPane(table),
                BorderLayout.CENTER);



        setVisible(true);

    }



    private void loadRestaurants() {


        try {


            BufferedReader br =
                    new BufferedReader(
                    new FileReader(
                    "data/restaurant.txt"));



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
                    "No Restaurant Data Found"
            );

        }

    }

}