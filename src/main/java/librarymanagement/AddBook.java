package librarymanagement;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class AddBook extends JFrame {

    JTextField bookName, author, quantity;

    public AddBook() {

        setTitle("Add Books");
        setSize(400, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(null);

        JLabel title = new JLabel("ADD NEW BOOK");
        title.setBounds(120, 20, 200, 30);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        panel.add(title);

        JLabel nameLabel = new JLabel("Book Name:");
        nameLabel.setBounds(40, 80, 100, 25);
        panel.add(nameLabel);

        bookName = new JTextField();
        bookName.setBounds(150, 80, 180, 25);
        panel.add(bookName);

        JLabel authorLabel = new JLabel("Author:");
        authorLabel.setBounds(40, 125, 100, 25);
        panel.add(authorLabel);

        author = new JTextField();
        author.setBounds(150, 125, 180, 25);
        panel.add(author);

        JLabel quantityLabel = new JLabel("Quantity:");
        quantityLabel.setBounds(40, 170, 100, 25);
        panel.add(quantityLabel);

        quantity = new JTextField();
        quantity.setBounds(150, 170, 180, 25);
        panel.add(quantity);

        JButton save = new JButton("Save Book");
        save.setBounds(140, 230, 120, 35);
        panel.add(save);

        save.addActionListener(e -> saveBook());

        add(panel);
    }

    private void saveBook() {

        String name = bookName.getText().trim();
        String auth = author.getText().trim();
        String qty = quantity.getText().trim();

        if (name.isEmpty() || auth.isEmpty() || qty.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Please fill all fields!");
            return;
        }

        try {
            int q = Integer.parseInt(qty);

            if (q <= 0) {
                JOptionPane.showMessageDialog(this,
                        "Quantity must be greater than zero!");
                return;
            }

            Connection con = DBConnection.getConnection();

            if (con == null) {
                JOptionPane.showMessageDialog(this,
                        "Database connection failed!");
                return;
            }

            String sql = "INSERT INTO books (book_name, author, quantity) VALUES (?, ?, ?)";

            PreparedStatement pst = con.prepareStatement(sql);

            pst.setString(1, name);
            pst.setString(2, auth);
            pst.setInt(3, q);

            pst.executeUpdate();

            JOptionPane.showMessageDialog(this,
                    "Book Added Successfully!");

            bookName.setText("");
            author.setText("");
            quantity.setText("");

            pst.close();
            con.close();

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                    "Enter a valid quantity!");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    e.getMessage());
        }
    }

    public static void main(String[] args) {
        new AddBook().setVisible(true);
    }
}