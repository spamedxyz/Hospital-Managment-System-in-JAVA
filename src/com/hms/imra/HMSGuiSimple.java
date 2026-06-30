package com.hms.imra;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
public class HMSGuiSimple extends JFrame {
    static final String DB_URL = "jdbc:mysql://localhost:3306/hospitaldb";
    static final String DB_USER = "root";
    static final String DB_PASS = "Allah.99";

    public HMSGuiSimple() {
        setTitle("Hospital Management System");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(350, 200);
        setLocationRelativeTo(null);
        
        JButton loginBtn = new JButton("Login");
        JButton registerBtn = new JButton("Register");
        JButton viewUsersBtn = new JButton("View Users");
        JButton bookAppointmentBtn = new JButton("Book Appointment");

        JPanel panel = new JPanel();
        panel.add(loginBtn);
        panel.add(registerBtn);
        panel.add(viewUsersBtn);
        panel.add(bookAppointmentBtn); 
        add(panel);

        loginBtn.addActionListener(e -> new LoginWindow());
        registerBtn.addActionListener(e -> new RegisterWindow());
        viewUsersBtn.addActionListener(e -> new ViewUsersWindow());
        bookAppointmentBtn.addActionListener(e -> new BookAppointmentWindow());
    }
    class LoginWindow extends JFrame {
        LoginWindow() {
            setTitle("Login");
            setSize(300, 180);
            setLocationRelativeTo(null);
            setLayout(new GridLayout(3, 2, 10, 10));

            JTextField userField = new JTextField();
            JPasswordField passField = new JPasswordField();
            JButton loginBtn = new JButton("Login");

            add(new JLabel("Username:"));
            add(userField);
            add(new JLabel("Password:"));
            add(passField);
            add(new JLabel());
            add(loginBtn);

            loginBtn.addActionListener(e -> {
                String username = userField.getText();
                String password = new String(passField.getPassword());
                try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS)) {
                    String sql = "SELECT * FROM Users WHERE username=? AND password=?";
                    PreparedStatement ps = conn.prepareStatement(sql);
                    ps.setString(1, username);
                    ps.setString(2, password);
                    ResultSet rs = ps.executeQuery();
                    if (rs.next()) {
                        JOptionPane.showMessageDialog(this, "Login successful! Welcome, " + username);
                        dispose();
                    } else {
                        JOptionPane.showMessageDialog(this, "Invalid username or password.");
                    }
                } catch (SQLException ex) {
                    JOptionPane.showMessageDialog(this, "DB Error: " + ex.getMessage());
                }
            });
            setVisible(true);
        }
    }
    class RegisterWindow extends JFrame {
        RegisterWindow() {
            setTitle("Register");
            setSize(350, 300);
            setLocationRelativeTo(null);
            setLayout(new GridLayout(7, 2, 10, 10));
            JTextField userField = new JTextField();
            JTextField emailField = new JTextField();
            JPasswordField passField = new JPasswordField();
            JComboBox<String> roleBox = new JComboBox<>(new String[]{"patient", "doctor"});
            JTextField addressField = new JTextField();
            JTextField phoneField = new JTextField();
            JButton regBtn = new JButton("Register");

            add(new JLabel("Username:")); add(userField);
            add(new JLabel("Email:")); add(emailField);
            add(new JLabel("Password:")); add(passField);
            add(new JLabel("Role:")); add(roleBox);
            add(new JLabel("Address:")); add(addressField);
            add(new JLabel("Phone:")); add(phoneField);
            add(new JLabel()); add(regBtn);

            regBtn.addActionListener(e -> {
                try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS)) {
                    String sql = "INSERT INTO Users (username, email, password, role, address, phone_number) VALUES (?, ?, ?, ?, ?, ?)";
                    PreparedStatement ps = conn.prepareStatement(sql);
                    ps.setString(1, userField.getText());
                    ps.setString(2, emailField.getText());
                    ps.setString(3, new String(passField.getPassword()));
                    ps.setString(4, (String)roleBox.getSelectedItem());
                    ps.setString(5, addressField.getText());
                    ps.setString(6, phoneField.getText());
                    ps.executeUpdate();
                    JOptionPane.showMessageDialog(this, "Registration successful!");
                    dispose();
                } catch (SQLIntegrityConstraintViolationException ex) {
                    JOptionPane.showMessageDialog(this, "Username, email, or phone already exists.");
                } catch (SQLException ex) {
                    JOptionPane.showMessageDialog(this, "DB Error: " + ex.getMessage());
                }
            });

            setVisible(true);
        }
    }
    class BookAppointmentWindow extends JFrame {
        BookAppointmentWindow() {
            setTitle("Book Appointment");
            setSize(350, 250);
            setLocationRelativeTo(null);
            setLayout(new GridLayout(5, 2, 10, 10));

            JTextField patientField = new JTextField();
            JComboBox<String> doctorBox = new JComboBox<>();
            JTextField dateField = new JTextField("YYYY-MM-DD");
            JTextField timeField = new JTextField("HH:MM:SS");
            JButton bookBtn = new JButton("Book");

            try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS)) {
                String sql = "SELECT username FROM Users WHERE role='doctor'";
                PreparedStatement ps = conn.prepareStatement(sql);
                ResultSet rs = ps.executeQuery();
                while (rs.next()) {
                    doctorBox.addItem(rs.getString("username"));
                }
            } catch (SQLException ex) {
                doctorBox.addItem("No doctors");
            }

            add(new JLabel("Patient Name:")); add(patientField);
            add(new JLabel("Doctor:")); add(doctorBox);
            add(new JLabel("Date:")); add(dateField);
            add(new JLabel("Time:")); add(timeField);
            add(new JLabel()); add(bookBtn);

            bookBtn.addActionListener(e -> {
                String patientUsername = patientField.getText();
                String doctorUsername = (String) doctorBox.getSelectedItem();
                String date = dateField.getText();
                String time = timeField.getText();

                if (patientUsername.isEmpty() || doctorUsername == null || date.isEmpty() || time.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Please fill all fields.");
                    return;
                }

                try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS)) {
                    
                    PreparedStatement ps1 = conn.prepareStatement("SELECT user_id FROM Users WHERE username = ?");
                    ps1.setString(1, patientUsername);
                    ResultSet rs1 = ps1.executeQuery();
                    if (!rs1.next()) {
                        JOptionPane.showMessageDialog(this, "Patient not found.");
                        return;
                    }
                    int patientId = rs1.getInt("user_id");

                    PreparedStatement ps2 = conn.prepareStatement("SELECT user_id FROM Users WHERE username = ?");
                    ps2.setString(1, doctorUsername);
                    ResultSet rs2 = ps2.executeQuery();
                    if (!rs2.next()) {
                        JOptionPane.showMessageDialog(this, "Doctor not found.");
                        return;
                    }
                    int doctorId = rs2.getInt("user_id");

                    String sql = "INSERT INTO Appointments (patient_id, doctor_id, appointment_date, appointment_time) VALUES (?, ?, ?, ?)";
                    PreparedStatement ps3 = conn.prepareStatement(sql);
                    ps3.setInt(1, patientId);
                    ps3.setInt(2, doctorId);
                    ps3.setString(3, date);
                    ps3.setString(4, time);
                    ps3.executeUpdate();

                    JOptionPane.showMessageDialog(this, "Appointment booked!");
                    dispose();

                } catch (SQLException ex) {
                    JOptionPane.showMessageDialog(this, "DB Error: " + ex.getMessage());
                }
            });
            setVisible(true);
        }
    }

    class ViewUsersWindow extends JFrame {
        ViewUsersWindow() {
            setTitle("All Users");
            setSize(500, 300);
            setLocationRelativeTo(null);

            JTextArea ta = new JTextArea();
            ta.setEditable(false);
            JScrollPane scroll = new JScrollPane(ta);
            add(scroll);

            try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS)) {
                String sql = "SELECT user_id, username, email, role, address, phone_number FROM Users";
                PreparedStatement ps = conn.prepareStatement(sql);
                ResultSet rs = ps.executeQuery();
                while (rs.next()) {
                    ta.append("ID: " + rs.getInt("user_id") +
                            ", Username: " + rs.getString("username") +
                            ", Email: " + rs.getString("email") +
                            ", Role: " + rs.getString("role") +
                            ", Address: " + rs.getString("address") +
                            ", Phone: " + rs.getString("phone_number") + "\n");
                }
            } catch (SQLException ex) {
                ta.setText("DB Error: " + ex.getMessage());
            }
            setVisible(true);
        }
    }

    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (Exception ignored) {}
        SwingUtilities.invokeLater(() -> new HMSGuiSimple().setVisible(true));
    }
}
