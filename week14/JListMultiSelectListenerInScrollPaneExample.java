package week14;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class JListMultiSelectListenerInScrollPaneExample extends JFrame{
    String[] names = {
            "Liam","Noah","Oliver","Elijah","James","William","Benjamin","Lucas","Henry","Theodore",
            "Jack","Levi","Alexander","Jackson","Mateo","Daniel","Michael","Mason","Sebastian","Ethan",
            "Logan","Owen","Samuel","Jacob","Asher","Aiden","John","Joseph","Wyatt","David",
            "Leo","Luke","Julian","Hudson","Grayson","Matthew","Ezra","Gabriel","Carter","Isaac",
            "Jayden","Luca","Anthony","Dylan","Lincoln","Thomas","Maverick","Elias","Josiah","Charles",
            "Caleb","Christopher","Ezekiel","Miles","Jaxon","Isaiah","Andrew","Joshua","Nathan","Nolan",
            "Adrian","Cameron","Santiago","Eli","Aaron","Ryan","Angel","Cooper","Waylon","Easton",
            "Kai","Christian","Landon","Colton","Roman","Axel","Brooks","Jonathan","Robert","Jameson",
            "Ian","Everett","Greyson","Wesley","Jeremiah","Hunter","Leonardo","Jordan","Jose","Bennett",
            "Silas","Nicholas","Parker","Beau","Weston","Austin","Connor","Carson","Dominic","Xavier"
    };

    public JListMultiSelectListenerInScrollPaneExample() {
        setTitle("Multi-Select JList Example");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(350, 250);
        JList list = new JList<>(names);

        // Enable multiple selection
        list.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);

        JTextArea output = new JTextArea(5, 20);

        // Listener for multiple selection
        list.addListSelectionListener( e-> {
            if (!e.getValueIsAdjusting()) {

                // Get all selected values
                List selectedItems = list.getSelectedValuesList();

                // Display them
                output.setText("Selected:\n");
                for (Object item : selectedItems) {
                    output.append(item.toString() + "\n");
                }
            }
        });

        setLocationRelativeTo(null);
        add(new JScrollPane(list), BorderLayout.WEST);
        add(new JScrollPane(output), BorderLayout.CENTER);

        setVisible(true);

    }
    static void main() {
        SwingUtilities.invokeLater(JListMultiSelectListenerInScrollPaneExample::new);
    }
}