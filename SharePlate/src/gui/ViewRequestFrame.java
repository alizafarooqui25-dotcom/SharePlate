package gui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.BufferedReader;
import java.io.FileReader;

public class ViewRequestFrame extends JFrame {

    JTable table;
    DefaultTableModel model;

    public ViewRequestFrame() {

        setTitle("Food Requests");

        setSize(700,400);

        setLocationRelativeTo(null);

        model = new DefaultTableModel();

        model.addColumn("NGO");
        model.addColumn("Contact");
        model.addColumn("Food");
        model.addColumn("Quantity");

        table = new JTable(model);

        loadRequests();

        add(new JScrollPane(table), BorderLayout.CENTER);

        setVisible(true);
    }

    private void loadRequests() {

        try {

            BufferedReader br =
                    new BufferedReader(
                    new FileReader("data/request.txt"));

            String line;

            while((line = br.readLine()) != null) {

                String data[] = line.split(",");

                model.addRow(data);
            }

            br.close();

        }
        catch(Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "No Requests Found"
            );
        }
    }
}