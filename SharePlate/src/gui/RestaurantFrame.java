package gui;

import javax.swing.*;
import java.awt.*;
import java.io.FileWriter;
import model.Restaurant;


public class RestaurantFrame extends JFrame {


    JTextField nameField;
    JTextField locationField;
    JTextField contactField;



    public RestaurantFrame() {


        setTitle("Register Restaurant");

        setSize(500,300);

        setLocationRelativeTo(null);



        JPanel panel =
                new JPanel(
                new GridLayout(4,2,10,10));



        panel.add(
                new JLabel("Restaurant Name"));



        nameField =
                new JTextField();



        panel.add(nameField);




        panel.add(
                new JLabel("Location"));



        locationField =
                new JTextField();



        panel.add(locationField);




        panel.add(
                new JLabel("Contact"));



        contactField =
                new JTextField();



        panel.add(contactField);




        JButton saveBtn =
                new JButton("Save Restaurant");



        saveBtn.addActionListener(e ->
                saveRestaurant());



        panel.add(saveBtn);



        add(panel);



        setVisible(true);

    }



    private void saveRestaurant() {


        if(nameField.getText().equals("") ||
           locationField.getText().equals("") ||
           contactField.getText().equals("")) {


            JOptionPane.showMessageDialog(
                    this,
                    "Please fill all fields");


            return;

        }



        try {


            Restaurant restaurant =
                    new Restaurant(
                    nameField.getText(),
                    locationField.getText(),
                    contactField.getText());



            FileWriter fw =
                    new FileWriter(
                    "data/restaurant.txt",
                    true);



            fw.write(
                    restaurant.toString()
                    +"\n");



            fw.close();



            JOptionPane.showMessageDialog(
                    this,
                    "Restaurant Saved!");



            nameField.setText("");

            locationField.setText("");

            contactField.setText("");

        }


        catch(Exception e) {


            JOptionPane.showMessageDialog(
                    this,
                    "Error Saving Restaurant");

        }

    }

}