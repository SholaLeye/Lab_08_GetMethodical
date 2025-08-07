import java.util.Scanner;

public class SafeInput {
    // 1. getNonZeroLenString
    public static String getNonZeroLenString(Scanner pipe, String prompt) {
        String retString = "";
        do {
            System.out.print("\n" + prompt + ": ");
            retString = pipe.nextLine();
        } while (retString.length() == 0);
        return retString;
    }

    // 2. getInt
    public static int getInt(Scanner pipe, String prompt) {
        int retValue = 0;
        boolean done = false;

        do {
            System.out.print(prompt + ": ");
            if (pipe.hasNextInt()) {
                retValue = pipe.nextInt();
                pipe.nextLine(); // Clear buffer
                done = true;
            } else {
                System.out.println("Invalid input. Please enter an integer.");
                pipe.nextLine(); // Clear bad input
            }
        } while (!done);

        return retValue;
    }


    // 3. getDouble
    public static double getDouble(Scanner pipe, String prompt) {
        double retValue = 0;
        boolean done = false;

        do {
            System.out.print(prompt + ": ");
            if (pipe.hasNextDouble()) {
                retValue = pipe.nextDouble();
                pipe.nextLine();
                done = true;
            } else {
                System.out.println("Invalid input. Please enter a decimal number.");
                pipe.nextLine();
            }
        } while (!done);

        return retValue;
    }


    // 4. getRangedInt
    public static int getRangedInt(Scanner pipe, String prompt, int low, int high) {
        int retValue = 0;
        boolean done = false;

        do {
            System.out.print(prompt + " [" + low + " - " + high + "]: ");
            if (pipe.hasNextInt()) {
                retValue = pipe.nextInt();
                pipe.nextLine();
                if (retValue >= low && retValue <= high) {
                    done = true;
                } else {
                    System.out.println("Input not in range. Try again.");
                }
            } else {
                System.out.println("Invalid input. Please enter an integer.");
                pipe.nextLine();
            }
        } while (!done);

        return retValue;
    }


    //5. getRangedDouble
    public static double getRangedDouble(Scanner pipe, String prompt, double low, double high) {
        double retValue = 0;
        boolean done = false;

        do {
            System.out.print(prompt + " [" + low + " - " + high + "]: ");
            if (pipe.hasNextDouble()) {
                retValue = pipe.nextDouble();
                pipe.nextLine();
                if (retValue >= low && retValue <= high) {
                    done = true;
                } else {
                    System.out.println("Input not in range. Try again.");
                }
            } else {
                System.out.println("Invalid input. Please enter a decimal number.");
                pipe.nextLine();
            }
        } while (!done);

        return retValue;
    }


    //6. getYNConfirm
    public static boolean getYNConfirm(Scanner pipe, String prompt) {
        String input;
        boolean valid = false;
        boolean result = false;

        do {
            System.out.print(prompt + " [Y/N]: ");
            input = pipe.nextLine().trim().toUpperCase();

            if (input.equals("Y")) {
                result = true;
                valid = true;
            } else if (input.equals("N")) {
                result = false;
                valid = true;
            } else {
                System.out.println("Invalid input. Please enter Y or N.");
            }
        } while (!valid);

        return result;
    }


    // 7.getRegExString
    public static String getRegExString(Scanner pipe, String prompt, String regEx) {
        String input;
        boolean valid = false;

        do {
            System.out.print(prompt + ": ");
            input = pipe.nextLine();
            if (input.matches(regEx)) {
                valid = true;
            } else {
                System.out.println("Input does not match required pattern. Try again.");
            }
        } while (!valid);

        return input;

    }

    // PrettyHeader
    public static void prettyHeader(String msg) {
        int totalWidth = 60;
        int padSize = (totalWidth - msg.length() - 6) / 2;
        String pad = "*".repeat(padSize);

        System.out.println("*".repeat(totalWidth));
        System.out.println("***" + pad + msg + pad + "***");
        System.out.println("*".repeat(totalWidth));
    }

}
