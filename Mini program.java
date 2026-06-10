import java.util.Scanner;

public class Main {

    static int calculateTotal(int[] marks) {
        int sum = 0;

        for(int i = 0; i < marks.length; i++) {
            sum = sum + marks[i];
        }

        return sum;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Name: ");
        String name = sc.next();

        System.out.print("Enter Age: ");
        int age = sc.nextInt();

        System.out.print("Enter CGPA: ");
        double cgpa = sc.nextDouble();

        System.out.print("Enter Grade: ");
        char grade = sc.next().charAt(0);

        int[] marks = new int[3];

        System.out.println("Enter 3 Marks:");

        for(int i = 0; i < 3; i++) {
            marks[i] = sc.nextInt();
        }

        int total = calculateTotal(marks);

        System.out.println("\n--- Student Details ---");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("CGPA: " + cgpa);
        System.out.println("Grade: " + grade);
        System.out.println("Total Marks: " + total);

        if(total >= 150) {
            System.out.println("Result: Pass");
        } else {
            System.out.println("Result: Fail");
        }

        sc.close();
    }
}