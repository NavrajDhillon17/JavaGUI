import java.awt.*;
import java.awt.event.*;
import java.time.*;
import java.time.format.DateTimeFormatter;
import javax.swing.*;
import javax.swing.border.*;

public class clock {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(clock::new);
    }

    public clock() {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}

        JFrame frame = new JFrame("Glass Clock");
        frame.setSize(900, 600);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JTabbedPane tabs = new JTabbedPane();
        tabs.setFont(new Font("Segoe UI", Font.BOLD, 15));

        tabs.add("Clock", digitalClock());
        tabs.add("Stopwatch", stopwatch());
        tabs.add("World Clock", worldClock());

        frame.add(tabs);
        frame.setVisible(true);
    }

    /* ================= DIGITAL CLOCK ================= */
    private JPanel digitalClock() {
        GradientPanel root = new GradientPanel();
        root.setLayout(new GridBagLayout());

        GlassCard card = new GlassCard();
        card.setLayout(new BorderLayout());

        JLabel time = new JLabel("", SwingConstants.CENTER);
        time.setFont(new Font("Segoe UI", Font.BOLD, 64));
        time.setForeground(Color.WHITE);

        JLabel date = new JLabel("", SwingConstants.CENTER);
        date.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        date.setForeground(new Color(200, 200, 200));

        card.add(time, BorderLayout.CENTER);
        card.add(date, BorderLayout.SOUTH);
        root.add(card);

        DateTimeFormatter tf = DateTimeFormatter.ofPattern("HH:mm:ss");
        DateTimeFormatter df = DateTimeFormatter.ofPattern("EEEE, dd MMM yyyy");

        new Timer(1000, e -> {
            time.setText(LocalTime.now().format(tf));
            date.setText(LocalDate.now().format(df));
        }).start();

        return root;
    }

    /* ================= STOPWATCH ================= */
    private JPanel stopwatch() {
        GradientPanel root = new GradientPanel();
        root.setLayout(new GridBagLayout());

        GlassCard card = new GlassCard();
        card.setLayout(new BorderLayout(10, 10));

        JLabel label = new JLabel("00 : 00", SwingConstants.CENTER);
        label.setFont(new Font("Segoe UI", Font.BOLD, 48));
        label.setForeground(Color.WHITE);

        JPanel controls = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        controls.setOpaque(false);

        JButton start = glassButton("Start");
        JButton stop = glassButton("Stop");
        JButton reset = glassButton("Reset");

        controls.add(start);
        controls.add(stop);
        controls.add(reset);

        card.add(label, BorderLayout.CENTER);
        card.add(controls, BorderLayout.SOUTH);
        root.add(card);

        final int[] sec = {0};

        Timer timer = new Timer(1000, e -> {
            sec[0]++;
            label.setText(String.format("%02d : %02d", sec[0] / 60, sec[0] % 60));
        });

        start.addActionListener(e -> timer.start());
        stop.addActionListener(e -> timer.stop());
        reset.addActionListener(e -> {
            timer.stop();
            sec[0] = 0;
            label.setText("00 : 00");
        });

        return root;
    }

    /* ================= WORLD CLOCK ================= */
    private JPanel worldClock() {
        GradientPanel root = new GradientPanel();
        root.setLayout(new BorderLayout(15, 15));

        JLabel info = new JLabel("Select a city", SwingConstants.CENTER);
        info.setForeground(Color.WHITE);
        info.setFont(new Font("Segoe UI", Font.BOLD, 18));
        info.setBorder(new EmptyBorder(10, 10, 10, 10));

        ImageIcon mapIcon = new ImageIcon(
                getClass().getResource("/images/map.jpeg")
        );
        JLabel map = new JLabel(mapIcon);
        map.setHorizontalAlignment(SwingConstants.CENTER);

        JPanel cities = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        cities.setOpaque(false);

        cities.add(cityButton("India", "Asia/Kolkata", info));
        cities.add(cityButton("New York", "America/New_York", info));
        cities.add(cityButton("London", "Europe/London", info));
        cities.add(cityButton("Sydney", "Australia/Sydney", info));

        root.add(info, BorderLayout.NORTH);
        root.add(map, BorderLayout.CENTER);
        root.add(cities, BorderLayout.SOUTH);

        return root;
    }

    private JButton cityButton(String name, String zoneId, JLabel info) {
        JButton b = glassButton(name);

        b.addActionListener(e -> {
            ZoneId zone = ZoneId.of(zoneId);
            DateTimeFormatter tf = DateTimeFormatter.ofPattern("HH:mm:ss");
            DateTimeFormatter df = DateTimeFormatter.ofPattern("dd MMM yyyy");

            info.setText(
                    name + " | " +
                    LocalTime.now(zone).format(tf) +
                    " | " +
                    LocalDate.now(zone).format(df)
            );
        });

        return b;
    }

    /* ================= UI COMPONENTS ================= */

    private JButton glassButton(String text) {
        JButton b = new JButton(text);
        b.setFont(new Font("Segoe UI", Font.BOLD, 14));
        b.setForeground(new Color(220, 220, 220));
        b.setBackground(new Color(30, 30, 40, 200));
        b.setOpaque(true);
        b.setFocusPainted(false);
        b.setBorder(new RoundedBorder(14));
        b.setPreferredSize(new Dimension(120, 40));

        b.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                b.setBackground(new Color(45, 45, 60, 220));
            }
            public void mouseExited(MouseEvent e) {
                b.setBackground(new Color(30, 30, 40, 200));
            }
        });

        return b;
    }

    /* ================= CUSTOM PANELS ================= */

    static class GradientPanel extends JPanel {
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g;
            GradientPaint gp = new GradientPaint(
                    0, 0, new Color(15, 15, 40),
                    getWidth(), getHeight(), new Color(0, 120, 180)
            );
            g2.setPaint(gp);
            g2.fillRect(0, 0, getWidth(), getHeight());
        }
    }

    static class GlassCard extends JPanel {
        GlassCard() {
            setOpaque(false);
            setBorder(new EmptyBorder(25, 30, 25, 30));
            setPreferredSize(new Dimension(420, 220));
        }

        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                                RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(new Color(255, 255, 255, 35));
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30);
        }
    }

    static class RoundedBorder implements Border {
        private final int r;
        RoundedBorder(int r) { this.r = r; }

        public Insets getBorderInsets(Component c) {
            return new Insets(r, r, r, r);
        }

        public boolean isBorderOpaque() { return false; }

        public void paintBorder(Component c, Graphics g, int x, int y, int w, int h) {
            g.setColor(new Color(255, 255, 255, 80));
            g.drawRoundRect(x, y, w - 1, h - 1, r, r);
        }
    }
}
