public class MyProfile {
    public static void main(String args[]){
        // 1. Declaring and Initializing Variables (දත්ත වර්ග සහ විචල්‍ය)

        //String
        String name = "Riflan Mohamed";

        //integer
        int age = 38;

        // double (දශම සංඛ්‍යා)
        double hourlyRate = 150.75;

        // boolean (සත්‍ය/අසත්‍ය)
        boolean isLearningJava = true;

        // char (තනි අකුර)
        char initial = 'R'; 


        // 2. Printing variables (විචල්‍ය print කිරීම)
        // අපි දැන් "Hello, " වගේ වචනයක් එක්ක variable එකක අගය එකතු කරලා (concat) print කරමු.

        System.out.println("--- My Profile ---");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Initial: "+initial);
        System.out.println("Hourly Rate: $" + hourlyRate);
        System.out.println("Learning Java: " + isLearningJava);    


        // 3. Using Operators (ක්‍රියාකරුවන් භාවිතය)
        int currentYear = 2025;
        int birthYear = currentYear - age;
        System.out.println("Birth Year: " + birthYear);

        System.out.println("Calculated Birth Year: " + birthYear);

    }
}
