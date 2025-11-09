public class AgeChecker {
    public static void main(String[] args) {
        int age = 13;

        System.out.println("Checking age: " + age);
        /*
         * if (age >= 18) {
         * System.out.println("You are an adult.");
         * } else {
         * System.out.println("You are a minor.");
         * }
         */

        if (age < 13) {
            System.out.println("You are a child.");
        } else if (age < 18) {
            System.out.println("You are a teenager.");
        } else {
            System.out.println("You are an adult.");
        }
    }
}
