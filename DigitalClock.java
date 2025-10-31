import java.text.SimpleDateFormat;
import java.util.Date;

public class DigitalClock extends Thread {

    @Override
    public void run() {
        SimpleDateFormat formatter = new SimpleDateFormat("HH:mm:ss"); // 24-hour format
        while (true) {
            Date now = new Date();
            String time = formatter.format(now);
            System.out.print("\r Current Time: " + time); // \r refreshes on same line

            try {
                Thread.sleep(1000); // Pause for 1 second
            } catch (InterruptedException e) {
                System.out.println("Clock interrupted!");
            }
        }
    }

    public static void main(String[] args) {
        DigitalClock clock = new DigitalClock();
        clock.start(); // Start clock thread
    }
}