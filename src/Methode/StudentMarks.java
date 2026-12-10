
import java.util.Scanner;

public class StudentMarks {

    // Method 1: Calculate Total
    static int calculateTotal(int a, int b, int c) {
        return a + b + c;
    }

    // Method 2: Calculate Average
    static double calculateAverage(int total) {
        return total / 3.0;
    }

    // Method 3: Calculate Percentage
    static double calculatePercentage(int total) {
        return (total / 300.0) * 100;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Maths marks: ");
        int maths = sc.nextInt();

        System.out.print("Enter Java marks: ");
        int java = sc.nextInt();

        System.out.print("Enter English marks: ");
        int english = sc.nextInt();

        int total = calculateTotal(maths, java, english);

        double average = calculateAverage(total);

        double percentage = calculatePercentage(total);

        System.out.println("Total Marks: " + total);
        System.out.println("Average: " + average);
        System.out.println("Percentage: " + percentage + "%");

        sc.close();
    }
}

