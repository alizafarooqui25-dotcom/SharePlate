package gui;

import javax.swing.*;
import java.awt.*;

public class WelcomeFrame extends JFrame {

    public WelcomeFrame() {

        setTitle("SharePlate - Food Donation System");

        setExtendedState(JFrame.MAXIMIZED_BOTH);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);


        // =========================================
        // MAIN PANEL
        // =========================================

        JPanel mainPanel = new JPanel();

        mainPanel.setLayout(
                new BoxLayout(
                        mainPanel,
                        BoxLayout.Y_AXIS));


        // =========================================
        // HEADER
        // =========================================

        JPanel headerPanel =
                new JPanel(
                        new BorderLayout());

        headerPanel.setBackground(
                Color.WHITE);

        headerPanel.setMaximumSize(
                new Dimension(
                        2000,
                        200));


        // LOGO

        ImageIcon logoIcon =
                new ImageIcon(
                        "images/logo.png");

        Image logoImage =
                logoIcon.getImage()
                        .getScaledInstance(
                                320,
                                180,
                                Image.SCALE_SMOOTH);

        JLabel logoLabel =
                new JLabel(
                        new ImageIcon(
                                logoImage));


        // CENTER LOGO

        headerPanel.add(
                logoLabel,
                BorderLayout.CENTER);


        // =========================================
        // HERO SECTION
        // =========================================

        JPanel heroPanel =
                new JPanel(
                        new GridLayout(
                                1,
                                2));


        // LEFT SIDE

        JPanel leftPanel =
                new JPanel();

        leftPanel.setLayout(
                new BoxLayout(
                        leftPanel,
                        BoxLayout.Y_AXIS));


        JLabel donationLabel =
                new JLabel(
                        "DONATION");

        donationLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        60));

        donationLabel.setForeground(
                Color.RED);

        donationLabel.setAlignmentX(
                Component.CENTER_ALIGNMENT);


        JLabel line1 =
                new JLabel(
                        "Together we can end hunger");

        line1.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        22));


        JLabel line2 =
                new JLabel(
                        "and build a better tomorrow.");

        line2.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        22));


        // DONATE FOOD BUTTON

        JButton donateBtn =
                new JButton(
                        "DONATE FOOD");

        donateBtn.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        18));

        donateBtn.addActionListener(
                e -> new DonateFoodFrame());


        leftPanel.add(
                donationLabel);

        leftPanel.add(
                Box.createVerticalStrut(
                        20));

        leftPanel.add(
                line1);

        leftPanel.add(
                line2);

        leftPanel.add(
                Box.createVerticalStrut(
                        25));

        leftPanel.add(
                donateBtn);


        // =========================================
        // RIGHT SIDE HERO IMAGE
        // =========================================

        JPanel rightPanel =
                new JPanel(
                        new GridBagLayout());


        ImageIcon foodIcon =
                new ImageIcon(
                        "images/foodbox.png");

        Image foodImage =
                foodIcon.getImage()
                        .getScaledInstance(
                                450,
                                350,
                                Image.SCALE_SMOOTH);

        JLabel foodImageLabel =
                new JLabel(
                        new ImageIcon(
                                foodImage));


        rightPanel.add(
                foodImageLabel);


        heroPanel.add(
                leftPanel);

        heroPanel.add(
                rightPanel);


        // =========================================
        // WHAT WE DO TITLE
        // =========================================

        JLabel whatWeDoTitle =
                new JLabel(
                        "What We Do",
                        JLabel.CENTER);

        whatWeDoTitle.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        22));


        // =========================================
        // WHAT WE DO CARDS
        // =========================================

        JPanel cardsPanel =
                new JPanel(
                        new GridLayout(
                                1,
                                4,
                                15,
                                15));


        // CARD 1 - CONNECT DONORS

        cardsPanel.add(
                createCard(
                        "Connect Donors",
                        "Connect generous donors",
                        "images/connectdonors.png"));


        // CARD 2 - COLLECT FOOD

        cardsPanel.add(
                createCard(
                        "Collect Food",
                        "Collect quality food",
                        "images/collectfood.png"));


        // CARD 3 - DISTRIBUTE FOOD

        cardsPanel.add(
                createCard(
                        "Distribute Food",
                        "Provide food to NGOs",
                        "images/distributefood.png"));


        // CARD 4 - REDUCE WASTE

        cardsPanel.add(
                createCard(
                        "Reduce Waste",
                        "Reduce food wastage",
                        "images/reducewaste.png"));


        // =========================================
        // QUICK ACCESS TITLE
        // =========================================

        JLabel quickTitle =
                new JLabel(
                        "Quick Access",
                        JLabel.CENTER);

        quickTitle.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        22));


        // =========================================
        // QUICK ACCESS PANEL
        // =========================================

        JPanel quickPanel =
                new JPanel(
                        new GridLayout(
                                2,
                                5,
                                10,
                                10));


        // REGISTER DONOR

        JButton registerBtn =
                new JButton(
                        "Register Donor");

        registerBtn.addActionListener(
                e -> new RegisterDonorFrame());

        quickPanel.add(
                registerBtn);


        // DONATE FOOD

        JButton donateFoodBtn =
                new JButton(
                        "Donate Food");

        donateFoodBtn.addActionListener(
                e -> new DonateFoodFrame());

        quickPanel.add(
                donateFoodBtn);


        // VIEW FOOD

        JButton viewFoodBtn =
                new JButton(
                        "View Food");

        viewFoodBtn.addActionListener(
                e -> new ViewFoodFrame());

        quickPanel.add(
                viewFoodBtn);


        // REQUEST FOOD

        JButton requestBtn =
                new JButton(
                        "Request Food");

        requestBtn.addActionListener(
                e -> new RequestFoodFrame());

        quickPanel.add(
                requestBtn);


        // VIEW REQUESTS

        JButton viewRequestsBtn =
                new JButton(
                        "View Requests");

        viewRequestsBtn.addActionListener(
                e -> new ViewRequestFrame());

        quickPanel.add(
                viewRequestsBtn);


        // RESTAURANTS

        JButton restaurantBtn =
                new JButton(
                        "Restaurants");

        restaurantBtn.addActionListener(
                e -> new RestaurantFrame());

        quickPanel.add(
                restaurantBtn);


        // VIEW RESTAURANTS

        JButton viewRestaurantBtn =
                new JButton(
                        "View Restaurants");

        viewRestaurantBtn.addActionListener(
                e -> new ViewRestaurantFrame());

        quickPanel.add(
                viewRestaurantBtn);


        // HISTORY

        JButton historyBtn =
                new JButton(
                        "History");

        historyBtn.addActionListener(
                e -> new DonationHistoryFrame());

        quickPanel.add(
                historyBtn);


        // EXIT

        JButton exitBtn =
                new JButton(
                        "Exit");

        exitBtn.addActionListener(
                e -> System.exit(0));

        quickPanel.add(
                exitBtn);


        // =========================================
        // FOOTER
        // =========================================

        JPanel footerPanel =
                new JPanel();

        footerPanel.setBackground(
                new Color(
                        255,
                        102,
                        0));


        JLabel footerText =
                new JLabel(
                        "SharePlate - Sharing today, caring always.");

        footerText.setForeground(
                Color.WHITE);

        footerPanel.add(
                footerText);


        // =========================================
        // ADD EVERYTHING TO MAIN PANEL
        // =========================================

        mainPanel.add(
                headerPanel);

        mainPanel.add(
                heroPanel);

        mainPanel.add(
                Box.createVerticalStrut(
                        10));

        mainPanel.add(
                whatWeDoTitle);

        mainPanel.add(
                cardsPanel);

        mainPanel.add(
                Box.createVerticalStrut(
                        10));

        mainPanel.add(
                quickTitle);

        mainPanel.add(
                quickPanel);

        mainPanel.add(
                Box.createVerticalStrut(
                        10));

        mainPanel.add(
                footerPanel);


        // =========================================
        // ADD MAIN PANEL TO FRAME
        // =========================================

        add(
                mainPanel);


        // SHOW WINDOW

        setVisible(true);
    }


    // =========================================
    // CREATE WHAT WE DO CARD
    // =========================================

    private JPanel createCard(
            String title,
            String text,
            String imagePath) {


        JPanel panel =
                new JPanel(
                        new BorderLayout());


        panel.setBorder(
                BorderFactory.createLineBorder(
                        Color.LIGHT_GRAY));


        // LOAD IMAGE

        ImageIcon icon =
                new ImageIcon(
                        imagePath);


        // RESIZE IMAGE

        Image image =
                icon.getImage()
                        .getScaledInstance(
                                100,
                                100,
                                Image.SCALE_SMOOTH);


        // IMAGE LABEL

        JLabel imageLabel =
                new JLabel(
                        new ImageIcon(
                                image),
                        JLabel.CENTER);


        // TITLE

        JLabel titleLabel =
                new JLabel(
                        title,
                        JLabel.CENTER);

        titleLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        16));


        // DESCRIPTION

        JLabel textLabel =
                new JLabel(
                        text,
                        JLabel.CENTER);


        // ADD IMAGE

        panel.add(
                imageLabel,
                BorderLayout.NORTH);


        // ADD TITLE

        panel.add(
                titleLabel,
                BorderLayout.CENTER);


        // ADD DESCRIPTION

        panel.add(
                textLabel,
                BorderLayout.SOUTH);


        return panel;
    }


    // =========================================
    // MAIN METHOD
    // =========================================

    public static void main(
            String[] args) {

        new WelcomeFrame();

    }

}