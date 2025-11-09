public class ReturnExample {
    public static void main(String[] args) {
        // Using void method
        printSum(5, 10);

        // Using method that returns an int
        int result = calculateSum(15, 25);
        System.out.println("The sum is (from return method): " + result);

        // Using method that returns a char
        int score = 85;
        char grade = getGrade(score);
        System.out.println("The grade for score " + score + " is: " + grade);
    }

    public static void printSum(int a, int b) {
        int sum = a + b;
        System.out.println("The sum is (from void method): " + sum);
    }

    public static int calculateSum(int a, int b) {
        int sum = a + b;
        return sum;
    }

    public static char getGrade(int score) {
        if (score >= 90)
            return 'A';
        else if (score >= 80)
            return 'B';
        else if (score >= 70)
            return 'C';
        else if (score >= 60)
            return 'D';
        else
            return 'F';
    }

}
