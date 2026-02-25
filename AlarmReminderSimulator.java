package TimeScheduling;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class AlarmReminderSimulator {
    private String title;
    private LocalDateTime alarmTime;
    private String note;

    public AlarmReminderSimulator(String t, LocalDateTime at, String n) {
        this.title = t;
        this.alarmTime = at;
        this.note = n;
    }

    public String toString() {
        return "Alarm[" + title + ", " + alarmTime + ", " + note + "]";
    }

    public static void run(Scanner sc) {
        System.out.println("=== Alarm Reminder ===");
        System.out.print("Enter title: ");
        String title = sc.nextLine();

        System.out.print("Enter date-time (yyyy-MM-dd HH:mm): ");
        String dt = sc.nextLine();
        LocalDateTime time = LocalDateTime.parse(dt, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));

        System.out.print("Enter note: ");
        String note = sc.nextLine();

        AlarmReminderSimulator obj = new AlarmReminderSimulator(title, time, note);
        DataManagement.saveData("alarms.txt", obj.toString());

        System.out.print("Enable notification? (y/n): ");
        if (sc.nextLine().equalsIgnoreCase("y")) {
            NotificationManager.scheduleNotification("Alarm: " + title, note, time);
            System.out.println("Notification scheduled.");
        } else {
            System.out.println("Alarm saved without live notification.");
        }
    }
}
