package librarymanagement;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class AddStudent extends JFrame {

    JTextField studentName, course, phone;

    public AddStudent() {

        setTitle("Add Student");
        setSize(400, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(null);

        JLabel title = new JLabel("ADD NEW STUDENT");
        title.setBounds(90, 20, 250, 30);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        panel.add(title);

        JLabel nameLabel = new JLabel("Student Name:");
        nameLabel.setBounds(40, 80, 110, 25);
        panel.add(nameLabel);

        studentName = new JTextField();
        studentName.setBounds(160, 80, 180, 25);
        panel.add(studentName);

        JLabel courseLabel = new JLabel("Course:");
        courseLabel.setBounds(40, 125, 100, 25);
        panel.add(courseLabel);

        course = new JTextField();
        course.setBounds(160, 125, 180, 25);
        panel.add(course);

        JLabel phoneLabel = new JLabel("Phone:");
        phoneLabel.setBounds(40, 170, 100, 25);
        panel.add(phoneLabel);

        phone = new JTextField();
        phone.setBounds(160, 170, 180, 25);
        panel.add(phone);

        JButton save = new JButton("Save Student");
        save.setBounds(130, 230, 140, 35);
        panel.add(save);

        save.addActionListener(e -> saveStudent());

        add(panel);
    }

    private void saveStudent() {

        String name = studentName.getText().trim();
        String courseName = course.getText().trim();
        String phoneNumber = phone.getText().trim();

        if (name.isEmpty() || courseName.isEmpty()
                || phoneNumber.isEmpty()) {

            JOptionPane.showMessageDialog(this,
                    "Please fill all fields!");
            return;
        }

        if (!phoneNumber.matches("[0-9]{10}")) {
            JOptionPane.showMessageDialog(this,
                    "Enter a valid 10 digit phone number!");
            return;
        }

        String sql = "INSERT INTO students "
                + "(student_name, course, phone) VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                JOptionPane.showMessageDialog(this,
                        "Database connection failed!");
                return;
            }

            PreparedStatement pst = con.prepareStatement(sql);

            pst.setString(1, name);
            pst.setString(2, courseName);
            pst.setString(3, phoneNumber);

            pst.executeUpdate();

            JOptionPane.showMessageDialog(this,
                    "Student Added Successfully!");

            studentName.setText("");
            course.setText("");
            phone.setText("");

            pst.close();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    e.getMessage());
        }
    }

    public static void main(String[] args) {
        new AddStudent().setVisible(true);
    }
}