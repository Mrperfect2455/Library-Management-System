package librarymanagement;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class LoginPage extends JFrame {

    JTextField username;
    JPasswordField password;

    public LoginPage() {

        setTitle("Library Management System - Login");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(Color.WHITE);

        JLabel title = new JLabel("LIBRARY LOGIN");
        title.setBounds(110, 20, 200, 30);
        title.setFont(new Font("Arial", Font.BOLD, 22));
        panel.add(title);

        JLabel userLabel = new JLabel("Username:");
        userLabel.setBounds(50, 80, 100, 25);
        panel.add(userLabel);

        username = new JTextField();
        username.setBounds(150, 80, 180, 25);
        panel.add(username);

        JLabel passLabel = new JLabel("Password:");
        passLabel.setBounds(50, 125, 100, 25);
        panel.add(passLabel);

        password = new JPasswordField();
        password.setBounds(150, 125, 180, 25);
        panel.add(password);

        JButton loginButton = new JButton("Login");
        loginButton.setBounds(140, 185, 110, 35);
        panel.add(loginButton);

        loginButton.addActionListener(e -> login());

        add(panel);
    }

    private void login() {

        String user = username.getText();
        String pass = new String(password.getPassword());

        try {
            Connection con = DBConnection.getConnection();

            if (con == null) {
                JOptionPane.showMessageDialog(this,
                        "Database connection failed!");
                return;
            }

            String sql = "SELECT * FROM users WHERE username=? AND password=?";

            PreparedStatement pst = con.prepareStatement(sql);

            pst.setString(1, user);
            pst.setString(2, pass);

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {

    JOptionPane.showMessageDialog(this,
            "Login Successful!");

    dispose();
    new Dashboard().setVisible(true);
}else {

                JOptionPane.showMessageDialog(this,
                        "Invalid Username or Password!");

            }

            rs.close();
            pst.close();
            con.close();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    public static void main(String[] args) {

        new LoginPage().setVisible(true);

    }
}