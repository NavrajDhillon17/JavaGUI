import java.awt.*;
import javax.swing.*;
class MyLogin{
	public static void main(String [] arr){
		JFrame jf=new JFrame("Tick-tac");
		jf.setSize(500,400);
		jf.setLocationRelativeTo(null);
		GridLayout gr=new GridLayout(3,3,10,10);
		jf.setLayout(gr);
		Font f=new Font(Font.SERIF,3,50);
		for(int i=1;i<10;i++) {
			JButton bn=new JButton(" "+i);
			jf.add(bn);
			bn.setForeground(Color.RED);
			bn.setFont(f);
		}
		
		jf.getContentPane().setBackground(Color.CYAN);
		try{Thread.sleep(5000);} catch(InterruptedException e) {
			e.printStackTrace();
		};
		jf.setTitle("Dhillon");
		jf.setVisible(true);
	}
}
