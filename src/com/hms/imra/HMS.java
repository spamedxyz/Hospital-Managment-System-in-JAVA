package com.hms.imra;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.swing.JOptionPane;

import com.mysql.cj.Session;


public class HMS {

	public static void main(String[] args) {
		// TODO Auto-generated method stubection c=new Connection("");
		   final String DB_URL = "jdbc:mysql://localhost:3306/hospitaldb";
		   final String DB_USER = "root";
		   final String DB_PASS = "Allah.99"; // <-- Change this
		   try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS)) {
               String sql = "SELECT * FROM Users WHERE username=? AND password=?";
               PreparedStatement ps = conn.prepareStatement(sql);
               ps.setString(1, "Imra");
               ps.setString(2, "123");
               ResultSet rs = ps.executeQuery();
               if (rs.next()) {
                   JOptionPane.showMessageDialog(null, "Login successful!");
               } else {
                   JOptionPane.showMessageDialog(null, "Invalid credentials.");
               }
           } catch (SQLException ex) {
               JOptionPane.showMessageDialog(null, "DB Error: " + ex.getMessage());
           }

	}

}
