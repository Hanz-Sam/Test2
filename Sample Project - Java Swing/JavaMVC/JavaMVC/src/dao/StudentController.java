package dao;

import java.util.List;
import java.sql.DriverManager;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.io.FileInputStream;
import java.io.InputStream;
import java.io.IOException;
import java.util.Properties;

import pojo.Student;

public class StudentController{
	
	static Properties prop = new Properties();
    static String fileName = "app.config";
    static InputStream is;

	
	private static Connection connection;
	private static PreparedStatement indexStatement, showStatement, searchStatement, storeStatement, updateStatement, deleteStatement;
	
	private static String indexQuery = "SELECT * FROM students;";
	private static String showQuery = "SELECT * FROM students WHERE id=?;";
	private static String searchQuery = "SELECT * FROM students WHERE name LIKE ? AND age LIKE ?;";
	private static String storeQuery = "INSERT INTO students (name, age) VALUES (?, ?);";
	private static String updateQuery = "UPDATE students SET name=?, age=? WHERE id=?;";
	private static String deleteQuery = "DELETE FROM students WHERE id=?;";
	
	static {
		try {
			is = new FileInputStream(fileName);
			prop.load(is);
	
			String url = prop.getProperty("url");
			String user = prop.getProperty("user");
			String password = prop.getProperty("password");

			connection = DriverManager.getConnection(url, user, password);
			indexStatement = connection.prepareStatement(indexQuery);
			showStatement = connection.prepareStatement(showQuery);
			searchStatement = connection.prepareStatement(searchQuery);
			storeStatement = connection.prepareStatement(storeQuery, Statement.RETURN_GENERATED_KEYS);
			updateStatement = connection.prepareStatement(updateQuery);
			deleteStatement = connection.prepareStatement(deleteQuery);
		}catch (IOException | SQLException ex) {
			System.err.println(ex);
		}
	}
	
	public static List<Student> getAll(){
		List<Student> students = new ArrayList<Student>();
		try {
			ResultSet resultset = indexStatement.executeQuery();
			while (resultset.next()) {
				Integer id = resultset.getInt("id");
				String name = resultset.getString("name");
				Integer age = resultset.getInt("age");
				Student student = new Student(id, name, age);
				students.add(student);
			}
		}catch (SQLException ex) {
			System.err.println(ex);
		}
		return students;
	}
	
	public static Student getById(int pk){
		Student student = null;
		try {
			showStatement.setInt(1, pk);
			ResultSet resultset = showStatement.executeQuery();
			if(resultset.next()) {
				Integer id = resultset.getInt("id");
				String name = resultset.getString("name");
				Integer age = resultset.getInt("age");
				student = new Student(id, name, age);	
			}
		}catch (SQLException ex) {
			System.err.println(ex);
		}
		return student;
	}
	
	public static List<Student> search(Student example){
		List<Student> students = new ArrayList<Student>();
		try {
			searchStatement.setString(1, '%' + example.getName() + '%');
			searchStatement.setString(2, (example.getAge()!=0) ? example.getAge().toString():"%%");
			ResultSet resultset = searchStatement.executeQuery();
			while (resultset.next()) {
				Integer id = resultset.getInt("id");
				String name = resultset.getString("name");
				Integer age = resultset.getInt("age");
				Student student = new Student(id, name, age);
				students.add(student);
			}
		}catch (SQLException ex) {
			System.err.println(ex);
		}
		return students;
	}
	
	public static int insert(Student student){
		int last_inserted_id = 0;
		try {
			storeStatement.setString(1, student.getName());
			storeStatement.setInt(2, student.getAge());	
			storeStatement.executeUpdate();
			ResultSet rs = storeStatement.getGeneratedKeys();
			if(rs.next()){
				last_inserted_id = rs.getInt(1);
			}
		}catch (SQLException ex) {
			System.err.println(ex);
		}
		return last_inserted_id;
	}
	
	public static boolean update(Student student){
		int rowsUpdated = 0;
		try {
			updateStatement.setString(1, student.getName());
			updateStatement.setInt(2, student.getAge());
			updateStatement.setInt(3, student.getId());
			rowsUpdated = updateStatement.executeUpdate();
		}catch (SQLException ex) {
			System.err.println(ex);
		}
		return rowsUpdated > 0;
	}
	
	public static boolean delete(int pk){
		int rowsDeleted = 0;
		try {
			deleteStatement.setInt(1, pk);
			rowsDeleted = deleteStatement.executeUpdate();
		}catch (SQLException ex) {
			System.err.println(ex);
		}
		return rowsDeleted > 0;
	}
	
}