package TimeScheduling;
import java.time.*;
import java.util.*;

public class WorkingDaysCalculator {
    public static void run(Scanner sc) {
        System.out.println("=== Working Days Calculator ===");
        System.out.print("Start date (yyyy-MM-dd): ");
        LocalDate start = LocalDate.parse(sc.nextLine());

        System.out.print("End date (yyyy-MM-dd): ");
        LocalDate end = LocalDate.parse(sc.nextLine());

        long count = 0;
        LocalDate d = start;
        while (!d.isAfter(end)) {
            if (!(d.getDayOfWeek() == DayOfWeek.SATURDAY || d.getDayOfWeek() == DayOfWeek.SUNDAY)) {
                count++;
            }
            d = d.plusDays(1);
        }

        String result = "Working days between " + start + " and " + end + ": " + count;
        DataManagement.saveData("working_days.txt", result);

        System.out.println(result);
    }
}
