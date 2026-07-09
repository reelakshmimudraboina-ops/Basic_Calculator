package basicCalculator;
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Font;
import javax.swing.JFrame;
import javax.swing.JTextField;
public class Calculator  extends JFrame{
	JTextField display;
	public Calculator() {
		ActionHandler actionHandler;
		ButtonPanel  buttonPanel; 
		setLayout(new BorderLayout());
		display = new JTextField();
		display.setEditable(false);
		display.setFont(new Font("Arial",Font.BOLD,30));
		add(display,BorderLayout.NORTH);
		 actionHandler =new ActionHandler(display);
		 buttonPanel=new ButtonPanel(actionHandler);
		 add(buttonPanel,BorderLayout.CENTER); 
		setTitle(" Calculator");
		setSize(300,400);
		setVisible(true);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}
	public static void main(String[] args) {
		new Calculator();
	}
}
