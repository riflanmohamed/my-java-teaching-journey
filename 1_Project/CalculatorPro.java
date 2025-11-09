public class CalculatorPro {
    public static void main(String[] args) {
        System.out.println("Welcome to CalculatorPro!");

        int sum = add(10, 5);
        System.out.println("10 + 5 = " + sum);
        int difference = substract(10, 5);
        System.out.println("10 - 5 = " + difference);
        int product = multiply(10, 5);
        System.out.println("10 * 5 = " + product);
        double quotient = divide(10, 3);
        System.out.println("10 / 3 = " + quotient);
    }
    public static int add(int a, int b){
        return a + b;
    }

    public static int substract(int a, int b){
        return a - b;
    }

    public static int multiply(int a, int b){
        return a * b;
    }

    public static double divide(int a, int b){
        return (double) a / b;
    }
}
