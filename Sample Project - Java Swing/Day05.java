import java.awt.event.WindowEvent;
import java.awt.Window;
import java.awt.event.WindowAdapter;
import javax.swing.JOptionPane;
import javax.swing.JFrame;
import javax.swing.JMenuBar;
import javax.swing.JMenu;
import javax.swing.JMenuItem;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Frame;
import javax.swing.JButton;
import java.awt.FlowLayout;
import java.awt.BorderLayout;

class Main8{
	public static void main(String[] args){
		JFrame frame = new JFrame();
		frame.setTitle("Sample Program");
		frame.setLocation(300,200);
		frame.setSize(800,400);

		frame.add(new JButton("A"));
		frame.add(new JButton("B"),BorderLayout.PAGE_START);
		frame.add(new JButton("C"),BorderLayout.LINE_START);
		frame.add(new JButton("D"),BorderLayout.LINE_END);
		frame.add(new JButton("E"),BorderLayout.PAGE_END);
		
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setVisible(true);	
	}
}

class Main9{
	public static void main(String[] args){
		JFrame frame = new JFrame();
		frame.setTitle("Sample Program");
		frame.setLocation(300,200);
		frame.setSize(800,400);
		
		frame.setLayout(new FlowLayout(FlowLayout.LEFT,30,0));
		
		frame.add(new JButton("A"));
		frame.add(new JButton("B"));
		frame.add(new JButton("C"));
		frame.add(new JButton("D"));
		frame.add(new JButton("E"));
		
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setVisible(true);	
	}
}