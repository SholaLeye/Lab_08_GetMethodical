public class CtoFTableDisplay {
    public static void main(String[] args) {
        System.out.println("Celsius\tFahrenheit");

        for (int c = -100; c <= 100; c += 5) {
            double f = c * 9.0 / 5.0 + 32;
            System.out.printf("%d\t%.1f\n", c, f);
        }
    }
}
