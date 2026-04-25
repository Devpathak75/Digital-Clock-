import javax.swing.*;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class digitalClock extends JFrame {

    private JLabel timeLabel;
    private SimpleDateFormat timeFormat;

    public digitalClock() {

        // Frame settings
        setTitle("Digital Clock");
        setSize(350, 150);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        // Time format
        timeFormat = new SimpleDateFormat("hh:mm:ss a");

        // Label for time
        timeLabel = new JLabel();
        timeLabel.setFont(new Font("Arial", Font.BOLD, 40));
        timeLabel.setForeground(Color.BLUE);

        add(timeLabel);

        setVisible(true);

        // Start clock using thread
        startClock();
    }

    public void startClock() {

        Thread t = new Thread(() -> {
            while (true) {
                String time = timeFormat.format(new Date());
                timeLabel.setText(time);

                try {
                    Thread.sleep(1000); // update every 1 second
                } catch (InterruptedException e) {
                    System.out.println(e);
                }
            }
        });

        t.start();
    }

    public static void main(String[] args) {
        new digitalClock();
    }
}