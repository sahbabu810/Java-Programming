package RecursionCon;
import java.util.Scanner;

class Practice {
     public static int test(int num) {
        // Base condition
        if (num == 1 || num == 0) {
            return 1;
        }
        // Recursive call (if block ke bahar)
        return num * test(num - 1);
    }
}

public class Recursion01 {
    // 'public' keyword add kiya gaya hai
    public static void main(String[] args) {
        System.out.println("Enter the Num: ");
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();

        Practice p = new Practice();
        int factorial = p.test(num);

        System.out.println("Factorial of " + num + " = " + factorial);
        sc.close();
    }
}

