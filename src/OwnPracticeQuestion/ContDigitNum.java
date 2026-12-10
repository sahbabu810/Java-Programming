package OwnPracticeQuestion;

import java.util.Scanner;

public class ContDigitNum {
    static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter Your Number: ");
        int num=sc.nextInt();

        int count=0;
        while(num>0){
            num=num/10;
            count++;
        }
        System.out.println("Count Digit is: "+count);
    }
}
