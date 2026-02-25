package TimeScheduling;
import java.time.LocalDate;
import java.util.Scanner;

public class SimpleCalendarWithHolidays {
    private LocalDate date;
    private String desc;

    public SimpleCalendarWithHolidays(LocalDate d, String s) {
        this.date = d;
        this.desc = s;
    }

    public String toString() {
        return "Holiday[" + date + ", " + desc + "]";
    }

    public static void run(Scanner sc) {
        System.out.println("=== Add Holiday ===");
        System.out.print("Enter holiday date (yyyy-MM-dd): ");
        LocalDate d = LocalDate.parse(sc.nextLine());

        System.out.print("Enter description: ");
        String desc = sc.nextLine();

        SimpleCalendarWithHolidays obj = new SimpleCalendarWithHolidays(d, desc);
        DataManagement.saveData("holidays.txt", obj.toString());

        System.out.print("Notify on the holiday morning? (y/n): ");
        if (sc.nextLine().equalsIgnoreCase("y")) {
            NotificationManager.scheduleNotification("Holiday Today!", desc, d.atStartOfDay());
            System.out.println("Holiday notification scheduled for " + d);
        } else {
            System.out.println("Holiday saved without notification.");
        }
    }
}
