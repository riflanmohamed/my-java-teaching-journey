public class ArrayExample {
    public static void main(String[] args){
        String[] studentNames = {"John", "Maria", "Riflan", "Kavindu"};
        System.out.println("First Student: " + studentNames[0]);
        System.out.println("Third Student: " + studentNames[2]);
        // 4. Array එකේ මුළු ප්‍රමාණය print කිරීම
        System.out.println("Total Students: " + studentNames.length);

        System.out.println("--- Full Student List ---");
        for(int i=0; i<studentNames.length; i++){
            System.out.println("Slot " + (i+1) + ": " + studentNames[i]);
        }
    }
}
