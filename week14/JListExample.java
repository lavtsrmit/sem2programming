package week14;
import javax.swing.*;
import java.awt.*;

public class JListExample extends JFrame {
    public JListExample() {
        setTitle("JList example");
        String[] names = {
                "Liam","Noah","Oliver"
        };
        JList list = new JList<>(names);
        list.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);

        // Label to show selected item
        JLabel label = new JLabel("Select a name");

        // Add ListSelectionListener
        list.addListSelectionListener(e -> {
            // Avoid extra events when adjusting
            if (!e.getValueIsAdjusting()) {
                String selected = list.getSelectedValue().toString();
                label.setText("Selected: " + selected);
            }
        });

        JMenuBar menuBar = new JMenuBar();
        JMenu fileMenu = new JMenu("File");
        JMenuItem newFile = new JMenuItem("New");
        JMenuItem openFile = new JMenuItem("Open");
        JMenuItem saveFile = new JMenuItem("Save");
        JMenuItem exitApp = new JMenuItem("Exit");
        fileMenu.add(newFile);
        fileMenu.add(openFile);
        fileMenu.add(saveFile);
        fileMenu.add(exitApp);

        JMenu helpMenu = new JMenu("Help");
        JMenuItem aboutMenuItem = new JMenuItem("About");
        JMenuItem searchHelpItem = new JMenuItem("Search Help");
        helpMenu.add(aboutMenuItem);
        helpMenu.add(searchHelpItem);

        menuBar.add(fileMenu);
        menuBar.add(helpMenu);

        this.add(menuBar, BorderLayout.NORTH);
        JPanel myPanel = new JPanel();

        JScrollPane myScrollPanel = new JScrollPane(list);


        myPanel.add(myScrollPanel);
        myPanel.add(label);

        this.add(myPanel);
        this.setSize(1000, 800);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);
        this.setVisible(true);

    }
        static void main() {
            //This will ensure that the GUI application events run in a separate Event dispatch thread
            SwingUtilities.invokeLater(JListExample::new);
        }
}

