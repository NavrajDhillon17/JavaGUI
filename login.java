import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
public class login {
	public static JTextField tf=new JTextField();

	public static JPasswordField pf=new JPasswordField();
	public static JFrame j=new JFrame("login");
	public static void main(String[] args) {
		j.setSize(500,500);
		j.setLocationRelativeTo(null);
		j.getContentPane().setBackground(Color.MAGENTA);
		j.setLayout(null);
		Font ff=new Font(Font.SERIF,1,24);
		//JTextField tf=new JTextField("name");
		j.add(tf);
		tf.setFont(ff);
		tf.setBounds(150,100,200,50);
		j.add(pf);
		pf.setFont(ff);
		pf.setBounds(150,180,200,50);
		JButton bn=new JButton("sign-in");
		j.add(bn);
		bn.setBounds(175,260,150,50);
		bn.addActionListener((a)->{
		String user=tf.getText();
		String pass=new String(pf.getPassword());
		j.setVisible(false);
		new hello(user,pass);
		});
		// TODO Auto-generated method stub
		j.setVisible(true);

	}

}
class hello{
	hello(String user,String pass) {
		JFrame w=new JFrame("home");
		w.setSize(500,500);
		w.setLayout(null);
		w.getContentPane().setBackground(Color.CYAN);
		w.setLocationRelativeTo(null);
		JLabel wel=new JLabel("Welcome "+user);
		Font f=new Font(Font.SERIF,1,24);
		wel.setBounds(100,100,350,30);
		wel.setForeground(Color.red);
		wel.setFont(f);
		w.add(wel);
		JLabel wl=new JLabel("pass-> "+pass);
		Font f1=new Font(Font.SERIF,1,24);
		wl.setBounds(100,200,350,30);
		wl.setForeground(Color.red);
		wl.setFont(f1);
		w.add(wl);
		
		w.setVisible(true);
		
	}
}
