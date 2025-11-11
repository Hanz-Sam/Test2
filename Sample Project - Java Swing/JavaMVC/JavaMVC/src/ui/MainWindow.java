package ui;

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
import javax.swing.JLabel;
import java.awt.Color;
import java.awt.Frame;
import java.io.File;
import java.io.IOException;

import javax.swing.ImageIcon;
import javax.imageio.ImageIO;

public class MainWindow extends JFrame{
	public MainWindow(){
		
		JMenuBar mb = new JMenuBar();
        JMenu menu1 = new JMenu("People");
		JMenu menu2 = new JMenu("Registration");
		
		JMenuItem item1 = new JMenuItem("Student");
		
		item1.addActionListener(new ActionListener() {
    			public void actionPerformed(ActionEvent evt){			
					getContentPane().removeAll();
					add(new StudentView());
					revalidate();
					repaint();				
    			}
		});
		
		JMenuItem item2 = new JMenuItem("Teacher");
		
		item2.addActionListener(new ActionListener() {
    			public void actionPerformed(ActionEvent evt) {
					JPanel customerReport = new JPanel();
					customerReport.setBackground(Color.red);
					
					getContentPane().removeAll();
					add(customerReport);
					revalidate();
					repaint();
    			}
		});
		
		menu1.add(item1);
		menu1.add(item2);
        mb.add(menu1);	
        mb.add(menu2);
		setJMenuBar(mb);
		try{
		add(new JLabel(new ImageIcon(ImageIO.read(new File("image/school.jpg")))));
		}catch(IOException exp){}
		setTitle("Sample Program");
		setLocation(300,200);
		setSize(800,400);
		setExtendedState(JFrame.MAXIMIZED_BOTH);
		addWindowListener(new MyWindowAdapter());
		setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
		setVisible(true);	
	}
}

class MyWindowAdapter extends WindowAdapter{
	public void	windowClosing(WindowEvent e){
		Window originator = e.getWindow();
		int option = JOptionPane.showConfirmDialog(
			originator,
			"Are you sure, that you want to close?"
		);  
		if(option == JOptionPane.YES_OPTION){ 		
			originator.dispose();  
		}
	}
}