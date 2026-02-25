package TimeScheduling;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.time.LocalDateTime;

public class NotificationManager {

    public static void showNotification(String title, String message) {
        try { Toolkit.getDefaultToolkit().beep(); } catch (Exception ignored) {}

        if (!SystemTray.isSupported()) {
            System.out.println("[" + title + "] " + message);
            return;
        }

        try {
            SystemTray tray = SystemTray.getSystemTray();
            Image img = new BufferedImage(1, 1, BufferedImage.TYPE_INT_ARGB);
            TrayIcon icon = new TrayIcon(img, "Reminder");
            icon.setImageAutoSize(true);
            tray.add(icon);

            icon.displayMessage(title, message, TrayIcon.MessageType.INFO);

            Thread.sleep(3000);
            tray.remove(icon);

        } catch (Exception e) {
            System.out.println("Notification error: " + e.getMessage());
        }
    }

    public static void scheduleNotification(String title, String message, LocalDateTime time) {
        Thread t = new Thread(() -> {
            try {
                while (LocalDateTime.now().isBefore(time)) {
                    Thread.sleep(4000);
                }
                showNotification(title, message);
            } catch (Exception ignored) {}
        });
        t.setDaemon(true);
        t.start();
    }
}
