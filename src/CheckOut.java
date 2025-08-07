import java.util.Scanner;

public class CheckOut {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        double total = 0.0;
        boolean more;

        do {
            double price = SafeInput.getRangedDouble(in, "Enter the price of your item", 0.50, 10.00);
            total += price;

            more = SafeInput.getYNConfirm(in, "Do you have more items?");
        } while (more);

        System.out.printf("Your total is: $%.2f\n", total);
    }
}
