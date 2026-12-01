package librarymanagement;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class ReturnBook extends JFrame {

    JTextField issueId;

    public ReturnBook() {

        setTitle("Return Books");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(null);

        JLabel title = new JLabel("RETURN BOOK");
        title.setBounds(110, 25, 200, 30);
        title.setFont(new Font("Arial", Font.BOLD, 22));
        panel.add(title);

        JLabel idLabel = new JLabel("Issue ID:");
        idLabel.setBounds(50, 100, 100, 25);
        panel.add(idLabel);

        issueId = new JTextField();
        issueId.setBounds(150, 100, 180, 25);
        panel.add(issueId);

        JButton returnButton = new JButton("Return Book");
        returnButton.setBounds(125, 165, 140, 35);
        panel.add(returnButton);

        returnButton.addActionListener(e -> returnBook());

        add(panel);
    }

    private void returnBook() {

        String idText = issueId.getText().trim();

        if (idText.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Please enter Issue ID!");
            return;
        }

        try {
            int id = Integer.parseInt(idText);

            if (id <= 0) {
                JOptionPane.showMessageDialog(this,
                        "Enter a valid Issue ID!");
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

                    String check = "SELECT book_id FROM issued_books "
                            + "WHERE issue_id=? AND status='Issued' FOR UPDATE";

                    PreparedStatement pst = con.prepareStatement(check);
                    pst.setInt(1, id);

                    ResultSet rs = pst.executeQuery();

                    if (!rs.next()) {
                        rs.close();
                        pst.close();
                        con.rollback();

                        JOptionPane.showMessageDialog(this,
                                "Invalid Issue ID or Book Already Returned!");
                        return;
                    }

                    int bId = rs.getInt("book_id");

                    rs.close();
                    pst.close();

                    String updateIssue = "UPDATE issued_books "
                            + "SET status='Returned' WHERE issue_id=?";

                    PreparedStatement updatePst =
                            con.prepareStatement(updateIssue);

                    updatePst.setInt(1, id);
                    updatePst.executeUpdate();
                    updatePst.close();

                    String updateBook = "UPDATE books "
                            + "SET quantity = quantity + 1 WHERE book_id=?";

                    PreparedStatement bookPst =
                            con.prepareStatement(updateBook);

                    bookPst.setInt(1, bId);
                    bookPst.executeUpdate();
                    bookPst.close();

                    con.commit();

                    JOptionPane.showMessageDialog(this,
                            "Book Returned Successfully!");

                    issueId.setText("");

                } catch (Exception e) {
                    con.rollback();
                    throw e;
                }
            }

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(this,
                    "Please enter a valid Issue ID!");

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this,
                    e.getMessage());
        }
    }

    public static void main(String[] args) {
        new ReturnBook().setVisible(true);
    }
}