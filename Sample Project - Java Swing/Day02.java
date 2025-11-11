import java.awt.Frame;
import java.awt.event.WindowListener;
import java.awt.event.WindowEvent;
import java.awt.Color;
import java.awt.Window;

class Main4{
	public static void main(String[] args){
		Frame frame = new Frame();
		frame.setTitle("Sample Program");
		frame.setLocation(300,200);
		frame.setSize(800,400);
		frame.addWindowListener(new MyWindowListener());
		frame.setVisible(true);	
	}
}

class MyWindowListener implements WindowListener{
	public void windowActivated(WindowEvent e){}
	public void	windowClosed(WindowEvent e){
		System.out.println("windowClosed");
	}
	public void	windowClosing(WindowEvent e){
		//System.out.println("windowClosing");
		Window originator = e.getWindow();
		//originator.setBackground(Color.PINK);
		originator.dispose();
		//originator.dispose();		
	}
	public void	windowDeactivated(WindowEvent e){
		System.out.println("windowDeactivated");
	}
	public void	windowDeiconified(WindowEvent e){}
	public void	windowIconified(WindowEvent e){}
	public void	windowOpened(WindowEvent e){}
}