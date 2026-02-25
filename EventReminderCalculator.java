package TimeScheduling;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class EventReminderCalculator {
    private String name;
    private LocalDateTime time;
    private String place;

    public EventReminderCalculator(String n, LocalDateTime t, String p) {
        this.name = n;
        this.time = t;
        this.place = p;
    }

    public String toString() {
        return "Event[" + name + ", " + time + ", " + place + "]";
    }

    public static void run(Scanner sc) {
        System.out.println("=== Event Reminder ===");
        System.out.print("Event name: ");
        String name = sc.nextLine();

        System.out.print("Event time (yyyy-MM-dd HH:mm): ");
        LocalDateTime t = LocalDateTime.parse(sc.nextLine(),
                DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));

        System.out.print("Location: ");
        String place = sc.nextLine();

        EventReminderCalculator obj = new EventReminderCalculator(name, t, place);
        DataManagement.saveData("events.txt", obj.toString());

        System.out.print("Enable notification? (y/n): ");
        if (sc.nextLine().equalsIgnoreCase("y")) {
            NotificationManager.scheduleNotification("Event: " + name, "Location: " + place, t);
            System.out.println("Event notification scheduled.");
        } else {
            System.out.println("Event saved without notification.");
        }
    }
}
