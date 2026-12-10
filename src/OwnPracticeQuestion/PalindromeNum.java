package OwnPracticeQuestion;

import java.util.Scanner;

public class PalindromeNum {
    static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number: ");
        int num=sc.nextInt();
        int temp=num;
        int rev=0,rem;

        while (temp!=0){
            rem=temp%10;
            rev=rev*10+rem;

            temp=temp/10;

        }
        if(num==rev){
            System.out.println(num+"number is palindrome");
        }
        else {
            System.out.println("not palindrome ");
        }
        
    }
}
