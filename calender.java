import java.awt.*;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.Month;
import java.awt.event.*;
import javax.swing.*;

public class calender {

    public static void main(String[] args) {
        JButton[] buttons = new JButton[49];
        JFrame cl = new JFrame("Calender");
        cl.setSize(900, 800);
        cl.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        cl.getContentPane().setBackground(new Color(128, 220, 244));
        cl.setResizable(false);
        cl.setLocationRelativeTo(null);
        cl.setLayout(null);

        JComboBox<Month> m = new JComboBox<Month>();
        for (Month mt : Month.values()) {
            m.addItem(mt);
        }
        cl.add(m);
        m.setBounds(200, 110, 120, 40);

        JComboBox<String> y = new JComboBox<String>();
        for (int i = 2000; i < 2101; i++) {
            y.addItem(" " + i);
        }
        cl.add(y);
        y.setBounds(350, 110, 120, 40);

        JButton b = new JButton("View");
        cl.add(b);
        b.setBounds(490, 110, 120, 40);

        JPanel p = new JPanel();
        GridLayout gl = new GridLayout(7, 7);
        p.setLayout(gl);

        for (int i = 0; i < 49; i++) {
            JButton bn = new JButton();
            buttons[i] = bn;
            p.add(bn);
        }
        cl.add(p);
        p.setBounds(40, 200, 800, 520);

        DayOfWeek[] day = DayOfWeek.values();
        for (int i = 0; i < 7; i++) {
            buttons[i].setLabel(day[i].toString());
        }

        class MyListener implements ActionListener {
            public void actionPerformed(ActionEvent e) {
                Month mnt = (Month) m.getSelectedItem();
                int year = Integer.parseInt(((String) y.getSelectedItem()).trim());
                LocalDate sel = LocalDate.of(year, mnt, 1);
                DayOfWeek dow = sel.getDayOfWeek();

                int dayValue = dow.getValue(); // 1 (Monday) to 7 (Sunday)
                int l = sel.lengthOfMonth();

                for (int i = 7; i <= 48; i++) {
                    buttons[i].setLabel("");
                }

                for (int i = 1; i <= l; i++) {
                    buttons[i + 7 + dayValue - 2].setLabel("" + i);
                }

                System.out.println(mnt + "\t" + year);
            }
        }

        MyListener ml = new MyListener();
        b.addActionListener(ml);

        cl.setVisible(true);
    }
}
