import  java.util.Scanner;
public class DevTest {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        // Testing getDouble
        double price = SafeInput.getDouble(in, "Enter the price of the item");
        System.out.println("The price you entered is: $" + price);

    }
}