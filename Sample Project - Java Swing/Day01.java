import javax.swing.JFrame;
import java.awt.Frame;
import java.awt.Window;

class Main1{
	public static void main(String[] args){
		JFrame jframe = new JFrame();
		jframe.setTitle("Sample Program");
		jframe.setLocation(300,200);
		jframe.setSize(300,200);
		jframe.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		jframe.setVisible(true);
	}	
		
}

class Main2{
	public static void main(String[] args){
		Frame frame = new Frame();
		frame.setTitle("Sample Program");
		frame.setLocation(300,200);
		frame.setSize(800,400);
		frame.setVisible(true);
	}	
}


class Main3{
	public static void main(String[] args){
		Window window = new Window(null);
		window.setLocation(300,200);
		window.setSize(800,400);
		window.setVisible(true);
	}	
}