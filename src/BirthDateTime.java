import java.util.Scanner;

public class BirthDateTime {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int year = SafeInput.getRangedInt(in, "Enter your birth year", 1900, 2025);
        int month = SafeInput.getRangedInt(in, "Enter your birth month", 1, 12);
        int day = SafeInput.getRangedInt(in, "Enter your birth day", 1, 31);
        int hour = SafeInput.getRangedInt(in, "Enter your birth hour", 0, 23);
        int minute = SafeInput.getRangedInt(in, "Enter your birth minute", 0, 59);

        System.out.printf("You were born on %d-%02d-%02d at %02d:%02d\n", year, month, day, hour, minute);
    }
}
