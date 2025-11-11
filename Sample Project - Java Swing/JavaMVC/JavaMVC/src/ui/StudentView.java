package ui;

import javax.swing.JFrame; 
import javax.swing.WindowConstants;
import javax.swing.JTable;
import javax.swing.JScrollPane;
import javax.swing.JPanel;
import javax.swing.JButton;
import javax.swing.JTextField;
import javax.swing.JSpinner;
import javax.swing.JLabel;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.event.ListSelectionListener;
import javax.swing.event.ListSelectionEvent;
import javax.swing.JOptionPane;
import javax.swing.ListSelectionModel;
import java.util.List;

import pojo.Student;
import dao.StudentController;

public class StudentView extends JPanel{
	
	private Student selectedStudent = null;
	ListSelectionListener lsl;

	public StudentView(){
		
		// Top Pane
		lblHeading = new JLabel("Student Management");
		lblHeading.setFont(new Font("Serif", Font.BOLD, 48));
		lblHeading.setForeground(Color.green);
		topPane = new JPanel();
		topPane.add(lblHeading);
		topPane.setPreferredSize(new Dimension(1200,100));
		
		// Left Pane
		lblName = new JLabel("Name");
		txtName =  new JTextField(22);
		lblAge = new JLabel("Age");
		spnrAge =  new JSpinner();
		spnrAge.setPreferredSize(new Dimension(250,20));

		
		btnInsert = new JButton("Insert");
		btnInsert.addActionListener(new ActionListener (){
			@Override
			public void actionPerformed(ActionEvent e) {
				insert();
			}
		});
		
		btnDelete = new JButton("Delete");
		btnDelete.setEnabled(false);
		btnDelete.addActionListener(new ActionListener (){
			@Override
			public void actionPerformed(ActionEvent e) { 
				delete();
			}
		});
		
		btnUpdate = new JButton("Update");
		btnUpdate.setEnabled(false);
		btnUpdate.addActionListener(new ActionListener (){
			@Override
			public void actionPerformed(ActionEvent e) {
				update();
			}	
		});
	
		leftPane = new JPanel();
		leftPane.setPreferredSize(new Dimension(300,500));
		leftPane.add(lblName);
		leftPane.add(txtName);
		leftPane.add(lblAge);
		leftPane.add(spnrAge);
		leftPane.add(btnInsert);
		leftPane.add(btnUpdate);
		leftPane.add(btnDelete);
		
		// Right Pane
		rightPane = new JPanel();
		rightPane.setPreferredSize(new Dimension(600,500));
		searchPane = new JPanel();
		searchPane.setPreferredSize(new Dimension(600,30));
		lblSearchName = new JLabel("Name");
		txtSearchName =  new JTextField(10);
		lblSearchAge = new JLabel("Age");
		txtSearchAge =  new JTextField(10);
		
		btnSearch = new JButton("Search");
		btnSearch.addActionListener(new ActionListener (){
			@Override
			public void actionPerformed(ActionEvent e) {
				search();
			}
		});
		
		btnSearchClear = new JButton("Clear");
		btnSearchClear.addActionListener(new ActionListener (){
			@Override
			public void actionPerformed(ActionEvent e) {
				searchClear();
			}
		});
		
		searchPane.add(lblSearchName);
		searchPane.add(txtSearchName);
		searchPane.add(lblSearchAge);
		searchPane.add(txtSearchAge);
		searchPane.add(btnSearch);
		searchPane.add(btnSearchClear);

		rightPane.add(searchPane);
		
		Object [] [] data = {};
		Object [] columns = {"Id", "Name", "Age"};

		table = new JTable(new DefaultTableModel(data,columns));
		table.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
		lsl = new ListSelectionListener() {
			public void valueChanged(ListSelectionEvent e) {
				if(!e.getValueIsAdjusting()){
					int row = table.getSelectedRow();
					
					int id = Integer.parseInt(table.getValueAt(row, 0).toString());
					String name = table.getValueAt(row, 1).toString();
					Integer age = Integer.parseInt(table.getValueAt(row, 2).toString());
					
					selectedStudent = new Student(id, name, age);
					
					txtName.setText(name);
					spnrAge.setValue(age);
					
					btnInsert.setEnabled(false);
					btnDelete.setEnabled(true);
					btnUpdate.setEnabled(true);
					
				}
			}
		};
		table.getSelectionModel().addListSelectionListener(lsl);

		scrollPane =  new JScrollPane(table);
		rightPane.add(scrollPane);
		
		add(topPane);
		add(leftPane);
		add(rightPane);
		
		fillTable(table);

	}
	
	private void fillTable(JTable table){
		DefaultTableModel model = (DefaultTableModel)table.getModel();
		model.setRowCount(0);
		List<Student> students = StudentController.getAll();
		
		students.forEach((student) -> {
			Object[] row = {student.getId(), student.getName(), student.getAge()};
			model.addRow(row);
		});	
	}
	
	private void insert(){
		String name = txtName.getText();
		Integer age = (Integer)spnrAge.getValue();
		Student student = new Student(name, age);
		int stu_id = StudentController.insert(student);
				
		if (stu_id != 0){
			DefaultTableModel model = (DefaultTableModel)table.getModel();
			Object [] row = {stu_id, name, age};
			model.addRow(row);
			txtName.setText("");
			spnrAge.setValue(0);
			JOptionPane.showMessageDialog(
				StudentView.this,
				"A new student with following detail were added." +					
				"\nName : " + student.getName() + 
				"\nAge: " + student.getAge(), 
				"New Student Added",
				JOptionPane.INFORMATION_MESSAGE
			);	
		}
	}
	
	private void update(){
		int option = JOptionPane.showConfirmDialog(
						StudentView.this,
						"Are you sure, that you want to update?"
			);  
		if(option == JOptionPane.YES_OPTION){
			Integer id = selectedStudent.getId();
			String name = txtName.getText();
			Integer age = (Integer)spnrAge.getValue();
			Student student = new Student(id, name, age);
			if(StudentController.update(student)){
				DefaultTableModel model = (DefaultTableModel)table.getModel();
				ListSelectionModel lsm = table.getSelectionModel();
				lsm.removeListSelectionListener(lsl);
				Object [] updatedrow = {id, name, age};
				int row = table.getSelectedRow();
				model.removeRow(row);
				model.insertRow(row, updatedrow);
				lsm.addListSelectionListener(lsl);
				txtName.setText("");
				spnrAge.setValue(0);
				btnInsert.setEnabled(true);
				btnDelete.setEnabled(false);
				btnUpdate.setEnabled(false);
				JOptionPane.showMessageDialog(
					StudentView.this,
					"Following detail were updated." +					
					"\nName : " + selectedStudent.getName() + " to " + student.getName() +
					"\nAge: " + selectedStudent.getAge() + " to " + student.getAge(), 
					"Student Updated",
					JOptionPane.INFORMATION_MESSAGE
				);	
			}
		}
	}
	
	
	private void delete(){
		int option = JOptionPane.showConfirmDialog(
						StudentView.this,
						"Are you sure, that you want to delete?"
		);  
		if(option == JOptionPane.YES_OPTION){
			if(StudentController.delete(selectedStudent.getId())){
				DefaultTableModel model = (DefaultTableModel)table.getModel();
				ListSelectionModel lsm = table.getSelectionModel();
				lsm.removeListSelectionListener(lsl);
				int row = table.getSelectedRow();
				model.removeRow(row);
				lsm.addListSelectionListener(lsl);
				txtName.setText("");
				spnrAge.setValue(0);
				btnInsert.setEnabled(true);
				btnDelete.setEnabled(false);
				btnUpdate.setEnabled(false);
			}	
		}
	}
	
	private void search(){
		String name = txtSearchName.getText();
		Integer age = 0;
		try{
			age = Integer.parseInt(txtSearchAge.getText());
		}catch(NumberFormatException e){}
		
		Student example = new Student(name, age);
			
		DefaultTableModel model = (DefaultTableModel)table.getModel();
		model.setRowCount(0);
		List<Student> students = StudentController.search(example);
		
		students.forEach((student) -> {
			Object[] row = {student.getId(), student.getName(), student.getAge()};
			model.addRow(row);
		});
	}
	
	private void searchClear(){
		txtSearchName.setText("");
		txtSearchAge.setText("");
		
		fillTable(table);
	}

	JLabel lblHeading;
	JPanel topPane;
	JButton btnInsert;
	JButton btnDelete;
	JButton btnUpdate;
	JLabel lblName;
	JTextField txtName;
	JLabel lblAge;
	JSpinner spnrAge;
	JPanel leftPane;
	JTable table;
	JPanel rightPane;
	JPanel searchPane;
	JScrollPane scrollPane;
	JButton btnSearch;
	JButton btnSearchClear;
	JLabel lblSearchName;
	JTextField txtSearchName;
	JLabel lblSearchAge;
	JTextField txtSearchAge;

}