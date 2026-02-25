package TimeScheduling;
import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n=== TIME SCHEDULING SYSTEM ===");
            System.out.println("1. Alarm Reminder");
            System.out.println("2. Weekly Planner");
            System.out.println("3. Simple Calendar With Holidays");
            System.out.println("4. Working Days Calculator");
            System.out.println("5. Time Table For School");
            System.out.println("6. Event Reminder");
            System.out.println("7. Meeting Scheduler");
            System.out.println("8. View File");
            System.out.println("0. Exit");
            System.out.print("Choose: ");

            String line = sc.nextLine();
            if(line.isEmpty()) {
                choice = -1;
            } else {
                try {
                    choice = Integer.parseInt(line);
                } catch (NumberFormatException e) {
                    choice = -1;
                }
            }

            switch (choice) {
                case 1 -> AlarmReminderSimulator.run(sc);
                case 2 -> WeeklyPlanner.run(sc);
                case 3 -> SimpleCalendarWithHolidays.run(sc);
                case 4 -> WorkingDaysCalculator.run(sc);
                case 5 -> TimeTableForSchool.run(sc);
                case 6 -> EventReminderCalculator.run(sc);
                case 7 -> MeetingSchedulerSimulator.run(sc);
                case 8 -> {
                    System.out.print("Enter file name: ");
                    DataManagement.readData(sc.nextLine());
                }
                case 0 -> System.out.println("Exiting...");
                default -> System.out.println("Invalid choice.");
            }
        } while (choice != 0);

        sc.close();
    }
}
