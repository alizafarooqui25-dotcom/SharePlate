package gui;

import javax.swing.*;
import java.awt.*;
import java.io.FileWriter;
import model.Donor;
import util.DonorList;

public class RegisterDonorFrame extends JFrame {

    JTextField nameField;
    JTextField contactField;
    JTextField areaField;
    JTextField typeField;

    private static DonorList donorList = new DonorList();

    public RegisterDonorFrame() {

        setTitle("Register Donor");
        setSize(500, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(5, 2, 10, 10));

        panel.add(new JLabel("Donor Name"));

        nameField = new JTextField();
        panel.add(nameField);

        panel.add(new JLabel("Contact"));

        contactField = new JTextField();
        panel.add(contactField);

        panel.add(new JLabel("Area"));

        areaField = new JTextField();
        panel.add(areaField);

        panel.add(new JLabel("Donor Type"));

        typeField = new JTextField();
        panel.add(typeField);

        JButton registerBtn = new JButton("Register");

        registerBtn.addActionListener(new java.awt.event.ActionListener() {

            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {

                saveDonor();

            }
        });

        panel.add(registerBtn);

        add(panel);

        setVisible(true);
    }

    private void saveDonor() {

        String name = nameField.getText();
        String contact = contactField.getText();
        String area = areaField.getText();
        String donorType = typeField.getText();

        if (name.equals("") ||
            contact.equals("") ||
            area.equals("") ||
            donorType.equals("")) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please fill all fields"
            );

            return;
        }

        try {

            Donor donor = new Donor(
                    name,
                    contact,
                    area,
                    donorType
            );

            // Add donor to ArrayList
            donorList.addDonor(donor);

            FileWriter fw = new FileWriter(
                    "data/donor.txt",
                    true
            );

            fw.write(donor.toString());
            fw.write("\n");

            fw.close();

            JOptionPane.showMessageDialog(
                    this,
                    "Donor Registered Successfully!"
            );

            nameField.setText("");
            contactField.setText("");
            areaField.setText("");
            typeField.setText("");

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Error Saving Donor: " + e.getMessage()
            );
        }
    }
}