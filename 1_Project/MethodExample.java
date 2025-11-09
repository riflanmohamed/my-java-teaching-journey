public class MethodExample {
    public static void main(String[] args) {
        System.out.println("Main method: Program Started.");
        greetUser("Riflan");
        greetUser("Gemini");

        addNumbers(10, 25);
        addNumbers(50, 77);

        System.out.println("Main method: Program Ended.");
    }
    public static void greetUser(String name) {
        System.out.println("Hello, " + name + "! Welcome.");
    }
    public static void addNumbers(int num1, int num2) {
        int sum = num1 + num2;
        System.out.println(num1 + " + " + num2 + " = " + sum);
    }
}
