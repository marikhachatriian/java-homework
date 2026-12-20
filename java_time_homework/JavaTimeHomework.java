package java_time_homework;

import java.time.DayOfWeek;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.Period;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.Scanner;
import java.util.Set;

/**
 * Homework exercises practicing the Java Date and Time API (java.time).
 */
public class JavaTimeHomework {

    /**
     * Entry point of the application that runs all 10 java.time tasks.
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Task 1 ===");
        printTodayDate();

        System.out.println("\n=== Task 2 ===");
        parseAndPrintDate();

        System.out.println("\n=== Task 3 ===");
        calculateAge("2000-06-15");

        System.out.println("\n=== Task 4 ===");
        addHundredDays(scanner);

        System.out.println("\n=== Task 5 ===");
        printCurrentTime();

        System.out.println("\n=== Task 6 ===");
        printWorldTimes();

        System.out.println("\n=== Task 7 ===");
        convertMeetingTime();

        System.out.println("\n=== Task 8 ===");
        calculateTimeDifference();

        System.out.println("\n=== Task 9 ===");
        checkWeekend(scanner);

        System.out.println("\n=== Task 10 ===");
        printAllZoneIds();

        scanner.close();
    }

    /**
     * Task 1: Uses LocalDate.now() to print today's date.
     */
    public static void printTodayDate() {
        LocalDate today = LocalDate.now();
        System.out.println("Today's date: " + today);
    }

    /**
     * Task 2: Parses the string "2025-12-31" into a LocalDate object and prints it.
     */
    public static void parseAndPrintDate() {
        String dateString = "2025-12-31";
        LocalDate parsedDate = LocalDate.parse(dateString);
        System.out.println("Parsed date: " + parsedDate);
    }

    /**
     * Task 3: Calculates and prints age in years from a given birthdate string using Period.between().
     */
    public static void calculateAge(String birthDateString) {
        LocalDate birthDate = LocalDate.parse(birthDateString);
        LocalDate currentDate = LocalDate.now();
        Period period = Period.between(birthDate, currentDate);
        System.out.println("Birthdate: " + birthDate + " -> Age: " + period.getYears() + " years");
    }

    /**
     * Task 4: Reads a date from user input, adds 100 days to it, and prints the new date.
     */
    public static void addHundredDays(Scanner scanner) {
        System.out.print("Enter a date (YYYY-MM-DD): ");
        String input = scanner.nextLine();
        LocalDate date = LocalDate.parse(input);
        LocalDate newDate = date.plusDays(100);
        System.out.println("Date after 100 days: " + newDate);
    }

    /**
     * Task 5: Uses LocalTime.now() to display the current system time.
     */
    public static void printCurrentTime() {
        LocalTime now = LocalTime.now();
        System.out.println("Current system time: " + now);
    }

    /**
     * Task 6: Prints the current time in Tokyo, New York, and Yerevan using ZonedDateTime.now().
     */
    public static void printWorldTimes() {
        ZonedDateTime tokyoTime = ZonedDateTime.now(ZoneId.of("Asia/Tokyo"));
        ZonedDateTime newYorkTime = ZonedDateTime.now(ZoneId.of("America/New_York"));
        ZonedDateTime yerevanTime = ZonedDateTime.now(ZoneId.of("Asia/Yerevan"));

        System.out.println("Tokyo time: " + tokyoTime);
        System.out.println("New York time: " + newYorkTime);
        System.out.println("Yerevan time: " + yerevanTime);
    }

    /**
     * Task 7: Converts a meeting scheduled at 2025-07-26T14:00 in Yerevan
     * to London and Los Angeles time zones.
     */
    public static void convertMeetingTime() {
        LocalDateTime meetingLocal = LocalDateTime.parse("2025-07-26T14:00");
        ZonedDateTime yerevanMeeting = ZonedDateTime.of(meetingLocal, ZoneId.of("Asia/Yerevan"));

        ZonedDateTime londonMeeting = yerevanMeeting.withZoneSameInstant(ZoneId.of("Europe/London"));
        ZonedDateTime laMeeting = yerevanMeeting.withZoneSameInstant(ZoneId.of("America/Los_Angeles"));

        System.out.println("Meeting in Yerevan: " + yerevanMeeting);
        System.out.println("Meeting in London: " + londonMeeting);
        System.out.println("Meeting in Los Angeles: " + laMeeting);
    }

    /**
     * Task 8: Calculates and prints the time difference between two LocalTime values using Duration.between().
     */
    public static void calculateTimeDifference() {
        LocalTime startTime = LocalTime.of(8, 0);
        LocalTime endTime = LocalTime.of(15, 45);

        Duration duration = Duration.between(startTime, endTime);
        long hours = duration.toHours();
        long minutes = duration.toMinutesPart();

        System.out.println("Difference between " + startTime + " and " + endTime + ": "
                + hours + " hours and " + minutes + " minutes");
    }

    /**
     * Task 9: Asks the user to enter a date and checks whether it falls on a Saturday or Sunday.
     */
    public static void checkWeekend(Scanner scanner) {
        System.out.print("Enter a date to check if it's a weekend (YYYY-MM-DD): ");
        String input = scanner.nextLine();
        LocalDate date = LocalDate.parse(input);
        DayOfWeek day = date.getDayOfWeek();

        if (day == DayOfWeek.SATURDAY || day == DayOfWeek.SUNDAY) {
            System.out.println(date + " is a " + day + " (Weekend!).");
        } else {
            System.out.println(date + " is a " + day + " (Not Saturday or Sunday).");
        }
    }

    /**
     * Task 10: Retrieves and prints all available time zone IDs.
     */
    public static void printAllZoneIds() {
        Set<String> zoneIds = ZoneId.getAvailableZoneIds();
        System.out.println("Total available time zones: " + zoneIds.size());
        for (String zone : zoneIds) {
            System.out.println(zone);
        }
    }
}
