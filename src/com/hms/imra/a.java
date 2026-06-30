package com.hms.imra;
import javax.swing.*;
import java.awt.*;
import java.sql.*;
public class a extends JFrame {
    static final String DB_URL = "jdbc:mysql://localhost:3306/imratanveer";
    static final String DB_USER = "root";
    static final String DB_PASS = "Allah.99";
    private JTextField student_idField, nameField,gradeField;
    private JButton insertButton, updateButton;
    public a() {
        setTitle("245232");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(500, 350);
        setLayout(null); 
        setLayout(new BorderLayout());
        setLocationRelativeTo(null);
        JLabel idLabel = new JLabel("Student ID:");
        idLabel.setBounds(30, 30, 80, 25);
        add(idLabel);
        student_idField =new JTextField();
        student_idField.setBounds(120, 30, 200, 25);
        add(student_idField);
        JLabel nameLabel =new JLabel("Name:");
        nameLabel.setBounds(30, 70, 80, 25);
        add(nameLabel);
        nameField =new JTextField();
        nameField.setBounds(120, 70, 200, 25);
        add(nameField);
        JLabel gradeLabel = new JLabel("Grade ");
        gradeLabel.setBounds(30, 120, 80, 25);
        add(gradeLabel);
        gradeField = new JTextField();
        gradeField.setBounds(120, 120, 200, 25);
        add(gradeField);
        insertButton = new JButton("INSERT");
        insertButton.setBounds(60, 150, 140, 30);
        add(insertButton);
        updateButton = new JButton("UPDATE");
        updateButton.setBounds(80, 180, 140, 30);
        add(updateButton);
        insertButton.addActionListener(e -> InsertRecord());
        updateButton.addActionListener(e -> UpdateRecord());
        setVisible(true);
    }

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
    }

    public void InsertRecord() {
        try (Connection conn = getConnection()) {
            String sql = "INSERT INTO records (Student_id, name,grade) VALUES (?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, Integer.parseInt(student_idField.getText()));
            ps.setString(2, nameField.getText());
            ps.setInt(3, Integer.parseInt(gradeField.getText()));
            int rows = ps.executeUpdate();
            showMessage(rows > 0 ? "Record inserted." : "Insert failed.");
        } catch (Exception e) {
            showMessage("Error: " + e.getMessage());
        }
    }

    public void UpdateRecord() {
        try (Connection conn = getConnection()) {
            String sql = "UPDATE records SET name = ?  AND grade=? WHERE Student_id = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, Integer.parseInt(student_idField.getText()));
            ps.setString(2, nameField.getText());
            ps.setInt(3, Integer.parseInt(gradeField.getText()));
            int rows = ps.executeUpdate();
            showMessage(rows > 0 ? "Record updated." : "Update failed.");
        } catch (Exception e) {
            showMessage("Error: " + e.getMessage());
        }
    }

    public void showMessage(String message) {
        JOptionPane.showMessageDialog(this, message);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new a());
    }
}
