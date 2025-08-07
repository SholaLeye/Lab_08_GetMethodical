import  java.util.Scanner;
public class DevTest {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        // Testing getRangedDouble
        double shoeSize = SafeInput.getRangedDouble(in, "Enter your shoe size", 5.0, 15.0);
        System.out.println("Your shoe size is: " + shoeSize);


    }
}