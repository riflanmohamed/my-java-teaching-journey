public class GradeCalculator {
    public static void main(String[] args) {
        System.out.println("Checking grades:");
        findGrade(95); // Test 1: A
        findGrade(82); // Test 2: B
        findGrade(45); // Test 3: F
    }

    public static void findGrade(int score) {
        if (score >= 90) {
            System.out.println("Grade: A");
        } else if (score >= 80) {
            System.out.println("Grade: B");
        } else if (score >= 70) {
            System.out.println("Grade: C");
        } else if (score >= 60) {
            System.out.println("Grade: D");
        } else {
            System.out.println("Grade: F");

        }
    }
}
