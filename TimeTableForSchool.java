package TimeScheduling;
import java.time.*;
import java.util.Scanner;

public class TimeTableForSchool {
    private DayOfWeek day;
    private LocalTime start;
    private LocalTime end;
    private String subject;

    public TimeTableForSchool(DayOfWeek d, LocalTime s, LocalTime e, String sub) {
        this.day = d;
        this.start = s;
        this.end = e;
        this.subject = sub;
    }

    public String toString() {
        return "Class[" + day + ", " + start + "-" + end + ", " + subject + "]";
    }

    public static void run(Scanner sc) {
        System.out.println("=== School Timetable ===");
        System.out.print("Day (e.g. MONDAY): ");
        DayOfWeek d = DayOfWeek.valueOf(sc.nextLine().toUpperCase());

        System.out.print("Start time (HH:mm): ");
        LocalTime start = LocalTime.parse(sc.nextLine());

        System.out.print("End time (HH:mm): ");
        LocalTime end = LocalTime.parse(sc.nextLine());

        System.out.print("Subject: ");
        String subject = sc.nextLine();

        TimeTableForSchool obj = new TimeTableForSchool(d, start, end, subject);
        DataManagement.saveData("timetable.txt", obj.toString());

        System.out.print("Schedule notification for this class today? (y/n): ");
        if (sc.nextLine().equalsIgnoreCase("y")) {
            NotificationManager.scheduleNotification("Class Reminder", subject, LocalDate.now().atTime(start));
            System.out.println("Class reminder scheduled for today at " + start);
        } else {
            System.out.println("Timetable entry saved without notification.");
        }
    }
}
