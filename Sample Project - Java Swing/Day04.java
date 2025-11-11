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

class Main7{
	public static void main(String[] args){
		JFrame frame = new JFrame();
		frame.setTitle("Sample Program");
		frame.setLocation(300,200);
		frame.setSize(800,400);
		frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
		
		JMenuBar mb = new JMenuBar();
        JMenu menu1 = new JMenu("Customer");
		JMenu menu2 = new JMenu("Supplier");
		JMenuItem item1 = new JMenuItem("Customer Management");
		JMenuItem item2 = new JMenuItem("Customer Report");
		
		menu1.add(item1);
		menu1.add(item2);
        mb.add(menu1);	
        mb.add(menu2);
        frame.setJMenuBar(mb);
		
		item1.addActionListener(new ActionListener() {
    			public void actionPerformed(ActionEvent evt) {
					JPanel customerView = new JPanel();
					customerView.setBackground(Color.green);
					frame.getContentPane().removeAll();
					frame.add(customerView);
					frame.revalidate();
					//frame.repaint();				
    			}
		});
		
		item2.addActionListener(new ActionListener() {
    			public void actionPerformed(ActionEvent evt) {
					JPanel customerReport = new JPanel();
					customerReport.setBackground(Color.red);
					frame.getContentPane().removeAll();
					frame.add(customerReport);
					frame.revalidate();
					//frame.repaint();
    			}
		});
		

		frame.addWindowListener(new MyWindowAdapter());
		frame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
		frame.setVisible(true);	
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