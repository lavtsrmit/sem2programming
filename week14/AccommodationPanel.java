package week14;

import javax.swing.*;
import java.awt.*;

public class AccommodationPanel extends JPanel {

    public AccommodationPanel(JTabbedPane tabs) {
        JLabel identityLabel = new JLabel("Accommodation Panel");
        this.add(identityLabel);
        CardLayout cardLayout = new CardLayout();
        setLayout(cardLayout);
        // Card 1
        JPanel welcomeCard = new JPanel();
        welcomeCard.add(new JLabel("Welcome Card"));
        JButton enterApp = new JButton("Enter");
        enterApp.addActionListener(e -> {
            cardLayout.next(this);
            remove(welcomeCard);
            tabs.setEnabledAt(1,true);
            tabs.setEnabledAt(2,true);
            tabs.setEnabledAt(3,true);

        });
        welcomeCard.add(enterApp);
        welcomeCard.setBackground(Color.CYAN);

        // Card 2
        JPanel accomodationCard = new JPanel();
        accomodationCard.add(new JLabel("This is Accommodation Panel"));
        accomodationCard.setBackground(Color.ORANGE);


        // Add cards to container
        add(welcomeCard, "Welcome");
        add(accomodationCard, "Accommodation");
    }



}
