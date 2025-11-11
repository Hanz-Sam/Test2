/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import Model.Employee;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.PreparedStatement;

/**
 *
 * @author hansika.s
 */
public class EmployeeController {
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
    
    public static boolean insert(Employee employee){
	//int last_inserted_id = 0;
        boolean result = false;
        
        String insertSql = "INSERT INTO employee (empId, fname, lname, designation)"
                + "VALUES (?, ?, ?, ?)";
        
	try {
            PreparedStatement insertStmt = connection.prepareStatement(insertSql);
            insertStmt.setInt(1, employee.getEmployeeId());
            insertStmt.setString(2, employee.getFirstName());
            insertStmt.setString(3, employee.getLastName());
            insertStmt.setString(4, employee.getDesignation());
            insertStmt.executeUpdate();
            
            result = true;
            
        }catch (SQLException ex) {
            System.err.println(ex);
        }
        return result;
    }
    
    public static boolean delete(int pk){
        String deleteSql = "DELETE FROM employee WHERE empId = ?";
	int rowsDeleted = 0;
	try {
            PreparedStatement deleteStmt = connection.prepareStatement(deleteSql);
            deleteStmt.setInt(1, pk);
            rowsDeleted = deleteStmt.executeUpdate();
	}catch (SQLException ex) {
            System.err.println(ex);
	}
	return rowsDeleted > 0;
    }
    
    public static boolean update(Employee employee){
        int rowsUpdated = 0;
        String updateSql = "UPDATE employee SET designation = ? "
                + "WHERE empId = ?";
        
	try {
            PreparedStatement updateStmt = connection.prepareStatement(updateSql);
            updateStmt.setString(1, employee.getDesignation());
            updateStmt.setInt(2, employee.getEmployeeId());
            
            rowsUpdated = updateStmt.executeUpdate();
	}catch (SQLException ex) {
            System.err.println(ex);
	}
	return rowsUpdated > 0;
    }
    
    public static Employee getById(int pk){
	Employee employee = null;
        String searchSql = "SELECT * FROM employee WHERE empId = ?";
        
	try {
            PreparedStatement searchStmt = connection.prepareStatement(searchSql);
            searchStmt.setInt(1, pk);
            ResultSet resultset = searchStmt.executeQuery();
	
            if(resultset.next()) {
                Integer id = resultset.getInt("empId");
		String fname = resultset.getString("fname");
		String lname = resultset.getString("lname");
                String designation = resultset.getString("designation");
		employee = new Employee(id, fname, lname, designation);	
            }
	}catch (SQLException ex) {
            System.err.println(ex);
	}
	return employee;
    }
}
