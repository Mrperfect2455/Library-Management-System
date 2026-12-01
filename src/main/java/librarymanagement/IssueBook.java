package librarymanagement;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import java.time.LocalDate;

public class IssueBook extends JFrame {

    JTextField bookId, studentId;

    public IssueBook() {

        setTitle("Issue Books");
        setSize(400, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(null);

        JLabel title = new JLabel("ISSUE BOOK");
        title.setBounds(120, 20, 200, 30);
        title.setFont(new Font("Arial", Font.BOLD, 22));
        panel.add(title);

        JLabel bookLabel = new JLabel("Book ID:");
        bookLabel.setBounds(40, 90, 100, 25);
        panel.add(bookLabel);

        bookId = new JTextField();
        bookId.setBounds(150, 90, 180, 25);
        panel.add(bookId);

        JLabel studentLabel = new JLabel("Student ID:");
        studentLabel.setBounds(40, 140, 100, 25);
        panel.add(studentLabel);

        studentId = new JTextField();
        studentId.setBounds(150, 140, 180, 25);
        panel.add(studentId);

        JButton issue = new JButton("Issue Book");
        issue.setBounds(130, 210, 130, 35);
        panel.add(issue);

        issue.addActionListener(e -> issueBook());

        add(panel);
    }

    private void issueBook() {

        try {

            int bId = Integer.parseInt(bookId.getText().trim());
            int sId = Integer.parseInt(studentId.getText().trim());

            if (bId <= 0 || sId <= 0) {
                JOptionPane.showMessageDialog(this,
                        "Enter valid IDs!");
                return;
            }

            try (Connection con = DBConnection.getConnection()) {

                if (con == null) {
                    JOptionPane.showMessageDialog(this,
                            "Database connection failed!");
                    return;
                }

                con.setAutoCommit(false);

                try {

                    String checkBook =
                            "SELECT quantity FROM books WHERE book_id=? FOR UPDATE";

                    PreparedStatement bookPst =
                            con.prepareStatement(checkBook);

                    bookPst.setInt(1, bId);

                    ResultSet bookRs = bookPst.executeQuery();

                    if (!bookRs.next()) {
                        con.rollback();
                        JOptionPane.showMessageDialog(this,
                                "Book ID not found!");
                        return;
                    }

                    if (bookRs.getInt("quantity") <= 0) {
                        con.rollback();
                        JOptionPane.showMessageDialog(this,
                                "Book is not available!");
                        return;
                    }

                    bookRs.close();
                    bookPst.close();

                    String checkStudent =
                            "SELECT student_id FROM students WHERE student_id=?";

                    PreparedStatement studentPst =
                            con.prepareStatement(checkStudent);

                    studentPst.setInt(1, sId);

                    ResultSet studentRs = studentPst.executeQuery();

                    if (!studentRs.next()) {
                        con.rollback();
                        JOptionPane.showMessageDialog(this,
                                "Student ID not found!");
                        return;
                    }

                    studentRs.close();
                    studentPst.close();

                    LocalDate today = LocalDate.now();
                    LocalDate dueDate = today.plusDays(7);

                    String insert = "INSERT INTO issued_books "
                            + "(book_id, student_id, issue_date, return_date, status) "
                            + "VALUES (?, ?, ?, ?, 'Issued')";

                    PreparedStatement pst =
                            con.prepareStatement(insert);

                    pst.setInt(1, bId);
                    pst.setInt(2, sId);
                    pst.setDate(3, Date.valueOf(today));
                    pst.setDate(4, Date.valueOf(dueDate));

                    pst.executeUpdate();
                    pst.close();

                    String update =
                            "UPDATE books SET quantity = quantity - 1 WHERE book_id=?";

                    PreparedStatement updatePst =
                            con.prepareStatement(update);

                    updatePst.setInt(1, bId);
                    updatePst.executeUpdate();
                    updatePst.close();

                    con.commit();

                    JOptionPane.showMessageDialog(this,
                            "Book Issued Successfully!\n"
                            + "Return Date: " + dueDate);

                    bookId.setText("");
                    studentId.setText("");

                } catch (Exception e) {
                    con.rollback();
                    throw e;
                }
            }

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(this,
                    "Please enter valid Book ID and Student ID!");

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this,
                    e.getMessage());
        }
    }

    public static void main(String[] args) {
        new IssueBook().setVisible(true);
    }
}