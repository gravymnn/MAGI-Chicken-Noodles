package src;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final ScheduleManager manager = new ScheduleManager();

    public static void main(String[] args) {
        ScheduleStorage.load(manager);

        boolean running = true;

        while (running) {
            System.out.println("\n===== TIMETABLE AND SCHEDULE MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Schedule");
            System.out.println("2. View Schedules");
            System.out.println("3. Edit Schedule");
            System.out.println("4. Delete Schedule");
            System.out.println("5. Clear All Schedules");
            System.out.println("6. Save Schedules");
            System.out.println("7. Exit");

            int choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1:
                    addSchedule();
                    break;
                case 2:
                    displaySchedules();
                    break;
                case 3:
                    editSchedule();
                    break;
                case 4:
                    deleteSchedule();
                    break;
                case 5:
                    clearSchedules();
                    break;
                case 6:
                    ScheduleStorage.save(manager);
                    break;
                case 7:
                    ScheduleStorage.save(manager);
                    running = false;
                    System.out.println("Thank you for using the system!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
        scanner.close();
    }

    private static void addSchedule() {
        System.out.println("\n===== ADD SCHEDULE =====");
        try {
            Schedule schedule = createSchedule();
            manager.add(schedule);
            System.out.println("Schedule added successfully!");
        } catch (IllegalArgumentException e) {
            System.out.println("Unable to add schedule: " + e.getMessage());
        }
    }

    private static void editSchedule() {
        System.out.println("\n===== EDIT SCHEDULE =====");
        Schedule[] sorted = manager.getSortedSchedules();
        if (sorted.length == 0) {
            System.out.println("No schedules available.");
            return;
        }
        displaySchedules();
        int displayedIndex = readInt("Enter schedule number to edit: ") - 1;
        if (displayedIndex < 0 || displayedIndex >= sorted.length) {
            System.out.println("Invalid schedule number.");
            return;
        }
        Schedule selected = sorted[displayedIndex];
        int actualIndex = manager.indexOfReference(selected);

        System.out.println("\nEnter the updated schedule information.");
        try {
            Schedule updated = createSchedule();
            manager.edit(actualIndex, updated);
            System.out.println("Schedule updated successfully!");
        } catch (IllegalArgumentException e) {
            System.out.println("Unable to edit schedule: " + e.getMessage());
        }
    }

    private static void deleteSchedule() {
        System.out.println("\n===== DELETE SCHEDULE =====");
        Schedule[] sorted = manager.getSortedSchedules();
        if (sorted.length == 0) {
            System.out.println("No schedules available.");
            return;
        }
        displaySchedules();
        int displayedIndex = readInt("Enter schedule number to delete: ") - 1;
        if (displayedIndex < 0 || displayedIndex >= sorted.length) {
            System.out.println("Invalid schedule number.");
            return;
        }
        String confirmation = readNonEmpty("Confirm deletion? (Y/N): ");
        if (confirmation.equalsIgnoreCase("Y")) {
            int actualIndex = manager.indexOfReference(sorted[displayedIndex]);
            manager.delete(actualIndex);
            System.out.println("Schedule deleted successfully!");
        } else {
            System.out.println("Deletion cancelled.");
        }
    }

    private static void clearSchedules() {
        if (manager.getSize() == 0) {
            System.out.println("There are no schedules to clear.");
            return;
        }
        String confirmation = readNonEmpty("Are you sure you want to clear all schedules? (Y/N): ");
        if (confirmation.equalsIgnoreCase("Y")) {
            manager.clear();
            System.out.println("All schedules cleared.");
        } else {
            System.out.println("Operation cancelled.");
        }
    }

    private static void displaySchedules() {
        System.out.println("\n===== YOUR SCHEDULES =====");
        Schedule[] sorted = manager.getSortedSchedules();
        if (sorted.length == 0) {
            System.out.println("No schedules found.");
            return;
        }
        for (int i = 0; i < sorted.length; i++) {
            System.out.println((i + 1) + ". " + sorted[i].toDisplayString());
        }
    }

    private static Schedule createSchedule() {
        String title = readNonEmpty("Enter title: ");
        String date = readDate("Enter date (MM/DD): ");

        System.out.println("\nSelect schedule type:");
        System.out.println("1. Class");
        System.out.println("2. Meeting");
        System.out.println("3. Project");
        System.out.println("4. To Do");

        int type = readInt("Enter type: ");

        switch (type) {
            case 1:
                return createTimedSchedule(title, date, true);
            case 2:
                return createTimedSchedule(title, date, false);
            case 3:
                String deadline = readTime("Enter deadline (e.g. 5 PM): ");
                return new ProjectSchedule(title, date, deadline);
            case 4:
                return new TodoSchedule(title, date);
            default:
                throw new IllegalArgumentException("Invalid schedule type.");
        }
    }

    private static Schedule createTimedSchedule(String title, String date, boolean isClass) {
        String start = readTime("Enter start time (e.g. 9 AM): ");
        String end = readTime("Enter end time (e.g. 10:30 AM): ");
        String room = readNonEmpty("Enter room/location: ");

        if (isClass) {
            return new ClassSchedule(title, date, start, end, room);
        }
        return new MeetingSchedule(title, date, start, end, room);
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    private static String readNonEmpty(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = scanner.nextLine().trim();
            if (!value.isEmpty()) {
                return value;
            }
            System.out.println("This field cannot be empty.");
        }
    }

    private static String readDate(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                LocalDate.parse(input + "/" + LocalDate.now().getYear(), DateTimeFormatter.ofPattern("M/d/yyyy"));
                return input;
            } catch (DateTimeParseException e) {
                System.out.println("Invalid date. Please use MM/DD, such as 11/04.");
            }
        }
    }

    private static String readTime(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                TimeParser.parse(input);
                return input;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
