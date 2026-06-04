
import java.awt.*;
import javax.swing.*;

public class main extends JFrame {
@SuppressWarnings("unused")
private static main main;
public static void main (String[] args) {

SwingUtilities.invokeLater(() -> {main = new main();});
}

private StudentMangmentsSystem sms;

public main() {

        sms = new StudentMangmentsSystem();
        setTitle("Student Management System");
        setSize(500, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(9, 1, 10, 10));
        JButton addStudentBtn = new JButton("1-Add Student");
        JButton addSubjectBtn = new JButton("2-Add Subject");
        JButton searchStudentBtn = new JButton("3-Search Student");
        JButton calculateGPABtn = new JButton("4-Calculate GPA");
        JButton displayAllBtn = new JButton("5-Display All Students");
        JButton removeStudentBtn = new JButton("6-Remove Student");
        JButton removeSubjectBtn = new JButton("7-Remove Subject");
        JButton topStudentBtn = new JButton("8-Top GPA");
        JButton exitBtn = new JButton("9-Exit");
        panel.add(addStudentBtn);
        panel.add(addSubjectBtn);
        panel.add(searchStudentBtn);
        panel.add(calculateGPABtn);
        panel.add(displayAllBtn);
        panel.add(removeStudentBtn);
        panel.add(removeSubjectBtn);
        panel.add(topStudentBtn);
        panel.add(exitBtn);
        add(panel);
        // Add Student
        addStudentBtn.addActionListener(e -> {
        try {
                int id = Integer.parseInt(
                        JOptionPane.showInputDialog("Enter Student ID"));
                String name = JOptionPane.showInputDialog("Enter Student Name");
                String major = JOptionPane.showInputDialog("Enter Student Major");
                sms.addNewStudent(new Student(id, name, major));
                JOptionPane.showMessageDialog(this,
                        "Student Added Successfully");
        } catch (HeadlessException | NumberFormatException ex) {
                JOptionPane.showMessageDialog(this,
                        "Invalid Input");
        }
        });
        // Add Subject
        addSubjectBtn.addActionListener(e -> {
        try {
                int id = Integer.parseInt(
                        JOptionPane.showInputDialog("Enter Student ID"));
                String subjectName
                        = JOptionPane.showInputDialog("Enter Subject Name");
                int hours = Integer.parseInt(
                        JOptionPane.showInputDialog("Enter Credit Hours"));
                double grade = Double.parseDouble(
                        JOptionPane.showInputDialog("Enter Grade"));
                sms.addSubjectToStudents(
                        id,
                        new Subject(subjectName, hours, grade));
                JOptionPane.showMessageDialog(this,
                        "Subject Added Successfully");
        } catch (HeadlessException | NumberFormatException ex) {
                JOptionPane.showMessageDialog(this,
                        "Invalid Input");
        }
        });
        // Search Student
        searchStudentBtn.addActionListener(e -> {
        try {
                int id = Integer.parseInt(
                        JOptionPane.showInputDialog("Enter Student ID"));
                Student s = sms.searchAboStudent(id);
                if (s != null) {
                StringBuilder info = new StringBuilder();
                info.append("ID : ")
                        .append(s.getStudentId())
                        .append("\n");
                info.append("Name : ")
                        .append(s.getStudentName())
                        .append("\n");
                info.append("Major : ")
                .append(s.getStudentMajor())
                        .append("\n");
                // JOptionPane.showMessageDialog(this,info.toString());
                JOptionPane.showMessageDialog(this, s.getStudentInfo());
                } else {
                JOptionPane.showMessageDialog(this,
                "Student Not Found");
                }
        } catch (HeadlessException | NumberFormatException ex) {
                JOptionPane.showMessageDialog(this,
                        "Invalid Input");
        }
        });
        // GPA
        calculateGPABtn.addActionListener(e -> {
        try {
        int id = Integer.parseInt(
                        JOptionPane.showInputDialog("Enter Student ID"));
                Student s = sms.searchAboStudent(id);
                if (s != null) {
                JOptionPane.showMessageDialog(this,
                        "GPA = " + s.calcuateGPA());
                } else {
                JOptionPane.showMessageDialog(this,
                        "Student Not Found");
                }
        } catch (HeadlessException | NumberFormatException ex) {
                JOptionPane.showMessageDialog(this,
                        "Invalid Input");
        }
        });
        // Remove Student
        removeStudentBtn.addActionListener(e -> {
        int id = Integer.parseInt(
        JOptionPane.showInputDialog("Enter Student ID"));
        sms.removeStudent(id);
        JOptionPane.showMessageDialog(this,
                "Operation Completed");
        });
        // Remove Subject
        removeSubjectBtn.addActionListener(e -> {
        try {
                int id = Integer.parseInt(
                        JOptionPane.showInputDialog("Enter Student ID"));
                String subject
                        = JOptionPane.showInputDialog("Enter Subject Name");
                sms.removeSubjectFromStudent(id, subject);
                JOptionPane.showMessageDialog(this,
                        "Operation Completed");
        } catch (HeadlessException | NumberFormatException ex) {
                JOptionPane.showMessageDialog(this,
                        "Invalid Input");
        }
        });
        // Top Student
        topStudentBtn.addActionListener(e -> {
        Student top = sms.getTopStudent();
        if (top != null) {
                JOptionPane.showMessageDialog(this,
                        "Top Student : "
                        + top.getStudentName()
                        + "\nGPA : "
                        + top.calcuateGPA());
        } else {
                JOptionPane.showMessageDialog(this,
                        "No Students Found");
        }
        });
        // Display All Students
        displayAllBtn.addActionListener(e -> {
        StringBuilder data = new StringBuilder();
        for (Student s : sms.Students) {
                data.append("ID: ")
                        .append(s.getStudentId())
                        .append(" | Name: ")
                        .append(s.getStudentName())
                        .append(" | GPA: ")
                        .append(String.format("%.2f",
                                s.calcuateGPA()))
                        .append("\n");
        }
        if (data.length() == 0) {
                data.append("No Students Found");
        }
        JTextArea area = new JTextArea(data.toString());
        area.setEditable(false);
        JOptionPane.showMessageDialog(
                this,
                new JScrollPane(area)
        );
        });
        // Exit
        exitBtn.addActionListener(e -> System.exit(0));
        setVisible(true);
}

}
