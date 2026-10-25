package week14;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

class Student {
    private int id;
    private String name;
    private String course;

    public Student(int id, String name, String course) {
        this.id = id;
        this.name = name;
        this.course = course;
    }

    public String toString() {
        return id+" "+name+" "+course;
    }
}

public class JListMultiSelectListenerExample extends JFrame {

    public JListMultiSelectListenerExample() {
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(450, 350);


        Student s1 = new Student(1,"John", "Cert IV");
        Student s2 = new Student(2,"Jack", "Cert III");
        Student s3 = new Student(3,"James", "Diploma");
        Student s4 = new Student(4,"Jordon", "Associate Degree");

        ArrayList<Student> arrayListStudents = new ArrayList<>();
        arrayListStudents.add(s1);
        arrayListStudents.add(s2);
        arrayListStudents.add(s3);
        arrayListStudents.add(s4);

        JList<Object> list = new JList<>(arrayListStudents.toArray());

        // Enable multiple selection
        list.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);

        JTextArea output = new JTextArea(5, 20);

        // Listener for multiple selection
        list.addListSelectionListener( e-> {
            if (!e.getValueIsAdjusting()) {

                // Get all selected values
                List<Object> selectedItems = list.getSelectedValuesList();

                // Display them
                output.setText("Selected:\n");
                for (Object item : selectedItems) {
                    output.append(item.toString() + "\n");
                }
            }
        });

        this.setLocationRelativeTo(null);
        JPanel listPanel = new JPanel();
        listPanel.add(list);
        this.add(listPanel, BorderLayout.WEST);
        JPanel outputPanel = new JPanel();
        outputPanel.add(output);
        this.add(outputPanel, BorderLayout.CENTER);

        this.setVisible(true);

    }
     static void main() {
        SwingUtilities.invokeLater(JListMultiSelectListenerExample::new);
    }
}
