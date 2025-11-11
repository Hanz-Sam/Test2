/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import Model.User;
import Model.Employee;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 *
 * @author hansika.s
 */
public class AdminController {
    private static Connection connection;
    
    static{
        try {
            String url = "jdbc:mysql://localhost:3306/abccompany";
            String user = "root";
            String password = "R00t@123";
            
            connection = DriverManager.getConnection(url, user, password);
        }catch (SQLException ex) {
            System.err.println(ex);
        }
    }
    
    public static User getByUsername(String username){
	User user = null;
        String searchUser = "SELECT * FROM user WHERE username = ?";
        
	try {
            PreparedStatement searchStmt = connection.prepareStatement(searchUser);
            searchStmt.setString(1, username);
            ResultSet resultset = searchStmt.executeQuery();
	
            if(resultset.next()){
		String uname = resultset.getString("username");
		String password = resultset.getString("password");
                String role = resultset.getString("role");
		user = new User(uname, password, role);	
            }
	}catch (SQLException ex) {
            System.err.println(ex);
	}
	return user;
    }
}
