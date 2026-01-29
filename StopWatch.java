import javax.swing.*;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class StopWatch extends JFrame {
    JLabel clockLabel = new JLabel();
    JLabel stopwatchLabel = new JLabel("00:00");
    JTextField alarmField = new JTextField(5);
    String alarmTime = "";
    Timer clockTimer, stopwatchTimer;
    int seconds = 0;
    boolean running = false;
    boolean alarmTriggered = false;

    public StopWatch() {
        setTitle("Clock & Stopwatch with Alarm");
        setSize(350, 250);
        setLayout(new GridLayout(5, 1));
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // Clock
        clockLabel.setHorizontalAlignment(SwingConstants.CENTER);
        clockLabel.setFont(new Font("Arial", Font.BOLD, 24));
        add(clockLabel);

        // Stopwatch
        stopwatchLabel.setHorizontalAlignment(SwingConstants.CENTER);
        stopwatchLabel.setFont(new Font("Arial", Font.BOLD, 30));
        add(stopwatchLabel);

        // Stopwatch Buttons
        JPanel stopwatchPanel = new JPanel();
        JButton start = new JButton("Start");
        JButton stop = new JButton("Stop");
        JButton reset = new JButton("Reset");
        stopwatchPanel.add(start);
        stopwatchPanel.add(stop);
        stopwatchPanel.add(reset);
        add(stopwatchPanel);

        // Alarm input
        JPanel alarmPanel = new JPanel();
        alarmPanel.add(new JLabel("Set Alarm (HH:mm):"));
        alarmPanel.add(alarmField);
        JButton setAlarmBtn = new JButton("Set Alarm");
        alarmPanel.add(setAlarmBtn);
        add(alarmPanel);

        // Clock Timer
        clockTimer = new Timer(1000, e -> {
            String time = new SimpleDateFormat("HH:mm:ss").format(new Date());
            clockLabel.setText(time);

            // Check alarm
            if (!alarmTime.isEmpty() && !alarmTriggered) {
                String now = new SimpleDateFormat("HH:mm").format(new Date());
                if (now.equals(alarmTime)) {
                    alarmTriggered = true;
                    Toolkit.getDefaultToolkit().beep(); // 🔊 Beep sound
                    JOptionPane.showMessageDialog(this, "⏰ Alarm! It's " + alarmTime);
                }
            }
        });
        clockTimer.start();

        // Stopwatch Timer
        stopwatchTimer = new Timer(1000, e -> {
            seconds++;
            stopwatchLabel.setText(String.format("%02d:%02d", seconds / 60, seconds % 60));
        });

        // Button Actions
        start.addActionListener(e -> {
            if (!running) {
                stopwatchTimer.start();
                running = true;
            }
        });

        stop.addActionListener(e -> {
            stopwatchTimer.stop();
            running = false;
        });

        reset.addActionListener(e -> {
            stopwatchTimer.stop();
            seconds = 0;
            stopwatchLabel.setText("00:00");
            running = false;
        });

        setAlarmBtn.addActionListener(e -> {
            alarmTime = alarmField.getText().trim();
            alarmTriggered = false;
            JOptionPane.showMessageDialog(this, "Alarm set for " + alarmTime);
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        new StopWatch();
    }
}
