import javax.swing.JFrame;
import javax.swing.GroupLayout;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JPasswordField;

class Main10{
	public static void main(String[] args){
		JFrame frame = new JFrame();
		frame.setTitle("Sample Program");
		frame.setLocation(300,200);
		frame.setSize(800,400);
		
		JLabel lblUsername = new JLabel("Username");
		JLabel lblPassword = new JLabel("Password");
		JTextField txtUsername = new JTextField();
		JPasswordField pwdPassword = new JPasswordField();
		
		GroupLayout layout = new GroupLayout(frame.getContentPane());
		frame.setLayout(layout);

		layout.setAutoCreateGaps(true);
		layout.setAutoCreateContainerGaps(true);

		GroupLayout.SequentialGroup hGroup = layout.createSequentialGroup();

		hGroup.addGroup(layout.createParallelGroup()
			.addComponent(lblUsername)
			.addComponent(lblPassword));
		hGroup.addGroup(layout.createParallelGroup()
			.addComponent(txtUsername)
			.addComponent(pwdPassword));
			
		layout.setHorizontalGroup(hGroup);

		GroupLayout.SequentialGroup vGroup = layout.createSequentialGroup();

		vGroup.addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
			.addComponent(lblUsername)
			.addComponent(txtUsername));
		vGroup.addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
			.addComponent(lblPassword)
			.addComponent(pwdPassword));
			
		layout.setVerticalGroup(vGroup);
		
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setVisible(true);	
	}
}

class Main11{
	public static void main(String[] args){
		System.out.println("Coming Soon");
	}
}