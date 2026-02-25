package TimeScheduling;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class MeetingSchedulerSimulator {

    public static void run(Scanner sc) {
        System.out.println("=== Meeting Scheduler ===");

        System.out.print("Meeting title: ");
        String title = sc.nextLine();

        System.out.print("Start (yyyy-MM-dd HH:mm): ");
        LocalDateTime start = LocalDateTime.parse(sc.nextLine(),
                DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));

        System.out.print("End (yyyy-MM-dd HH:mm): ");
        LocalDateTime end = LocalDateTime.parse(sc.nextLine(),
                DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));

        System.out.print("Participants: ");
        String participants = sc.nextLine();

        String data = "Meeting[" + title + ", " + start + ", " + end + ", " + participants + "]";
        DataManagement.saveData("meetings.txt", data);

        System.out.print("Enable notification for meeting start? (y/n): ");
        if (sc.nextLine().equalsIgnoreCase("y")) {
            NotificationManager.scheduleNotification("Meeting: " + title,
                    "Participants: " + participants, start);
            System.out.println("Meeting notification scheduled.");
        } else {
            System.out.println("Meeting saved without notification.");
        }
    }
}
