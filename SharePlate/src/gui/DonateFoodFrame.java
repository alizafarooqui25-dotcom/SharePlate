package gui;

import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.io.FileWriter;
import model.Food;

public class DonateFoodFrame extends JFrame {

    JTextField donorField;
    JTextField foodField;
    JTextField quantityField;
    JTextField expiryField;

    public DonateFoodFrame() {

        setTitle("Donate Food");

        setSize(500, 400);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(
                new GridLayout(5, 2, 10, 10)
        );

        panel.add(new JLabel("Donor Name"));

        donorField = new JTextField();

        panel.add(donorField);


        panel.add(new JLabel("Food Item"));

        foodField = new JTextField();

        panel.add(foodField);


        panel.add(new JLabel("Quantity"));

        quantityField = new JTextField();

        panel.add(quantityField);


        panel.add(new JLabel("Expiry Date"));

        expiryField = new JTextField();

        panel.add(expiryField);


        JButton donateBtn = new JButton("Donate");

        donateBtn.addActionListener(e -> saveFood());

        panel.add(donateBtn);


        add(panel);

        setVisible(true);
    }


    private void saveFood() {

        if (donorField.getText().trim().equals("") ||
            foodField.getText().trim().equals("") ||
            quantityField.getText().trim().equals("") ||
            expiryField.getText().trim().equals("")) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please fill all fields"
            );

            return;
        }


        try {

            // Create Food object
            Food food = new Food(
                    donorField.getText(),
                    foodField.getText(),
                    quantityField.getText(),
                    expiryField.getText()
            );


            // Create data folder if it does not exist
            File folder = new File("data");

            if (!folder.exists()) {
                folder.mkdirs();
            }


            // Open file in append mode
            FileWriter writer = new FileWriter(
                    "data/food.txt",
                    true
            );


            // Save food details
            writer.write(
                    food.getDonorName() + "," +
                    food.getFoodName() + "," +
                    food.getQuantity() + "," +
                    food.getExpiryDate() +
                    "\n"
            );


            writer.close();


            // Show success message
            JOptionPane.showMessageDialog(
                    this,
                    "Food Donation Saved!"
            );


            // Clear fields
            donorField.setText("");

            foodField.setText("");

            quantityField.setText("");

            expiryField.setText("");


        } catch (Exception e) {

            // Show actual error
            JOptionPane.showMessageDialog(
                    this,
                    "Error Saving Donation: " + e.getMessage()
            );

        }

    }

}