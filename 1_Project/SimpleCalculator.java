public class SimpleCalculator {
    public static void main(String[] args) {
        int num1 = 25;
        int num2 = 10;

        int sum = num1 + num2;
        int difference = num1 - num2;
        int product = num1 * num2;
        int intQuotient = num1 / num2;
        double doubleQuotient = (double) num1 / num2;

        System.out.println("Sum: " + sum);
        System.out.println("Difference: " + difference);
        System.out.println("Product: " + product);
        System.out.println("Int Quotient: " + intQuotient);
        System.out.println("Double Quotient: " + doubleQuotient);
    }
}
