package gui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.BufferedReader;
import java.io.FileReader;

public class ViewFoodFrame extends JFrame {


    JTable table;
    DefaultTableModel model;


    public ViewFoodFrame() {


        setTitle("Available Food");

        setSize(600,400);

        setLocationRelativeTo(null);



        model = new DefaultTableModel();



        model.addColumn("Donor");
        model.addColumn("Food");
        model.addColumn("Quantity");
        model.addColumn("Expiry");



        table = new JTable(model);



        loadFood();



        add(new JScrollPane(table), BorderLayout.CENTER);



        setVisible(true);

    }



    private void loadFood(){


        try {


            BufferedReader br =
                    new BufferedReader(
                    new FileReader("data/food.txt"));



            String line;



            while((line = br.readLine()) != null){


                String data[] = line.split(",");



                model.addRow(data);

            }



            br.close();



        }
        catch(Exception e){


            JOptionPane.showMessageDialog(
                    this,
                    "No Food Data Found"
            );

        }

    }

}