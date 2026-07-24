package gui;

import javax.swing.*;
import java.awt.*;
import java.io.FileWriter;
import model.FoodRequest;

public class RequestFoodFrame extends JFrame {


    JTextField ngoField;
    JTextField contactField;
    JTextField foodField;
    JTextField quantityField;



    public RequestFoodFrame() {


        setTitle("Request Food");

        setSize(500,400);

        setLocationRelativeTo(null);



        JPanel panel =
                new JPanel(
                new GridLayout(5,2,10,10));



        panel.add(
                new JLabel("NGO Name"));


        ngoField =
                new JTextField();


        panel.add(ngoField);



        panel.add(
                new JLabel("Contact"));


        contactField =
                new JTextField();


        panel.add(contactField);



        panel.add(
                new JLabel("Food Required"));


        foodField =
                new JTextField();


        panel.add(foodField);



        panel.add(
                new JLabel("Quantity"));


        quantityField =
                new JTextField();


        panel.add(quantityField);



        JButton requestBtn =
                new JButton("Request Food");



        requestBtn.addActionListener(e ->
                saveRequest());



        panel.add(requestBtn);



        add(panel);


        setVisible(true);

    }



    private void saveRequest() {



        if(ngoField.getText().equals("") ||
           contactField.getText().equals("") ||
           foodField.getText().equals("") ||
           quantityField.getText().equals("")) {


            JOptionPane.showMessageDialog(
                    this,
                    "Please fill all fields");


            return;

        }



        try {



            FoodRequest request =
                    new FoodRequest(
                    ngoField.getText(),
                    foodField.getText(),
                    quantityField.getText());



            FileWriter fw =
                    new FileWriter(
                    "data/request.txt",
                    true);



            fw.write(
                    request.getNgoName()+","+
                    contactField.getText()+","+
                    request.getFoodName()+","+
                    request.getQuantity()
                    +"\n");



            fw.close();



            JOptionPane.showMessageDialog(
                    this,
                    "Food Request Sent");



            ngoField.setText("");

            contactField.setText("");

            foodField.setText("");

            quantityField.setText("");



        }
        catch(Exception e) {


            JOptionPane.showMessageDialog(
                    this,
                    "Error Saving Request");

        }

    }

}