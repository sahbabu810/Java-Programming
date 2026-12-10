package OwnPracticeQuestion;

import java.util.Scanner;

public class factorial {
    static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the factorial num: ");
        int num=sc.nextInt();

        int mul=1;
        for(int i=1;i<=num;i++){

            mul=mul*i;

        }

        System.out.println("Factorial of " + num + " is: " + mul);
    }
}
