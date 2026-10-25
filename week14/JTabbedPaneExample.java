package week14;

import javax.swing.*;
import java.awt.*;

public class JTabbedPaneExample extends JFrame {

    public JTabbedPaneExample() {
       setTitle("JTabbedPane Example");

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

       JTabbedPane tabs = new JTabbedPane();
       AccommodationPanel panel1 = new AccommodationPanel(tabs);
       CustomerPanel panel2 = new CustomerPanel();
       CreateBundlesPanel panel3 = new CreateBundlesPanel();
       BundlesPanel panel4 = new BundlesPanel();

       tabs.addTab("Accommodations", panel1);
       tabs.addTab("Customers", panel2);
       tabs.addTab("Create Bundle", panel3);
       tabs.addTab("Bundles", panel4);
       tabs.setEnabledAt(1,false);
       tabs.setEnabledAt(2,false);
       tabs.setEnabledAt(3,false);
       add(tabs);
       setSize(1000, 800);
       setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
       setVisible(true);
       setLocationRelativeTo(null);
    }
     static void main() {
      SwingUtilities.invokeLater(JTabbedPaneExample::new);
    }
}