import  java.util.Scanner;
public class DevTest {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        // Testing getYNConfirm
        boolean continueGame = SafeInput.getYNConfirm(in, "Do you want to continue?");
        System.out.println("You chose to " + (continueGame ? "continue" : "exit") + ".");


    }
}