package librarymanagement;

import javax.swing.*;
import java.awt.*;

public class Dashboard extends JFrame {

    public Dashboard() {

        setTitle("Library Management System");
setSize(750, 650);
setLocationRelativeTo(null);
setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        JPanel panel = new JPanel();
        panel.setBackground(new Color(240, 245, 250));
        panel.setLayout(null);
        panel.setBackground(Color.WHITE);

        JLabel title = new JLabel("LIBRARY MANAGEMENT SYSTEM");
        title.setBounds(130, 30, 500, 40);
        title.setFont(new Font("Arial", Font.BOLD, 25));
        panel.add(title);
        
      
        JButton addBook = new JButton("Add Books");
        addBook.setBounds(100, 120, 200, 50);
        panel.add(addBook);

        JButton viewBook = new JButton("View Books");
        viewBook.setBounds(350, 120, 200, 50);
        panel.add(viewBook);

        JButton addStudent = new JButton("Add Students");
        addStudent.setBounds(100, 210, 200, 50);
        panel.add(addStudent);

        JButton issueBook = new JButton("Issue Books");
        issueBook.setBounds(350, 210, 200, 50);
        panel.add(issueBook);

        JButton returnBook = new JButton("Return Books");
        returnBook.setBounds(100, 300, 200, 50);
        panel.add(returnBook);

        JButton logout = new JButton("Logout");
        logout.setBounds(350, 300, 200, 50);
        panel.add(logout);
        
        JButton viewStudent = new JButton("View Students");
viewStudent.setBounds(225, 370, 200, 40);
panel.add(viewStudent);

JButton searchBook = new JButton("Search Books");
searchBook.setBounds(225, 480, 200, 40);
panel.add(searchBook);

JButton viewIssued = new JButton("View Issued Books");
viewIssued.setBounds(225, 430, 200, 40);
panel.add(viewIssued);

        addBook.addActionListener(e -> {
    new AddBook().setVisible(true);
});

        viewBook.addActionListener(e -> {
    new ViewBooks().setVisible(true);
});

        addStudent.addActionListener(e -> {
    new AddStudent().setVisible(true);
});
        viewStudent.addActionListener(e -> {
    new ViewStudents().setVisible(true);
});
        issueBook.addActionListener(e -> {
    new IssueBook().setVisible(true);
});

        returnBook.addActionListener(e -> {
    new ReturnBook().setVisible(true);
});
        viewIssued.addActionListener(e -> {
    new ViewIssuedBooks().setVisible(true);
});
        searchBook.addActionListener(e -> {
    new SearchBook().setVisible(true);
});

        
        logout.addActionListener(e -> {
            dispose();
            new LoginPage().setVisible(true);
        });

        add(panel);
    }

    public static void main(String[] args) {
        new Dashboard().setVisible(true);
    }
}