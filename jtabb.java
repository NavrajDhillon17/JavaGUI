import java.awt.*;
import javax.swing.*;
import java.time.*;
public class jtabb {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		JFrame j=new JFrame("Watch");
		j.setSize(600,500);
		j.setLocationRelativeTo(null);
		j.setResizable(false);
		j.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		j.getContentPane().setBackground(new Color(200,234,199));
		JTabbedPane jtp=new JTabbedPane();
		j.add(jtp);
		JPanel p1=new JPanel();
		p1.setBackground(Color.MAGENTA);
		jtp.addTab("clock",p1);
		JPanel p2=new JPanel();
		p2.setBackground(Color.cyan);
		jtp.addTab("Time",p2);
		JLabel l=new JLabel();
		p2.add(l);
		l.setFont(new Font("",2,40));
		Thread timer=new Thread(()->{
			while(true) {
				LocalTime t = LocalTime.now();
				l.setText(""+t);
			}
		});
		timer.start();
		j.setVisible(true);
		

	}

}
