package TimeScheduling;
import java.time.LocalDate;
import java.util.Scanner;

public class WeeklyPlanner {
    private LocalDate date;
    private String tasks;

    public WeeklyPlanner(LocalDate d, String t) {
        this.date = d;
        this.tasks = t;
    }

    public String toString() {
        return "WeeklyPlan[" + date + ", " + tasks + "]";
    }

    public static void run(Scanner sc) {
        System.out.println("=== Weekly Planner ===");
        System.out.print("Enter date (yyyy-MM-dd): ");
        LocalDate d = LocalDate.parse(sc.nextLine());

        System.out.print("Enter tasks: ");
        String tasks = sc.nextLine();

        WeeklyPlanner obj = new WeeklyPlanner(d, tasks);
        DataManagement.saveData("weekly_planner.txt", obj.toString());

        System.out.print("Send reminder tomorrow morning? (y/n): ");
        if (sc.nextLine().equalsIgnoreCase("y")) {
            NotificationManager.scheduleNotification("Tasks for " + d, tasks, d.atTime(9, 0));
            System.out.println("Reminder scheduled for " + d.atTime(9,0));
        } else {
            System.out.println("Weekly plan saved without notification.");
        }
    }
}
