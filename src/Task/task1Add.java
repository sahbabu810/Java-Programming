package Task;

import java.util.Scanner;

public class task1Add {
    static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the first Num1: ");
        int num1=sc.nextInt();
        System.out.print("Enter the second Num2: ");
        int num2=sc.nextInt();

        int sum=0;

        System.out.print("Output is:");
        if(num1<num2){
            for(int i=num1;i<=num2;i++){
                sum=sum+i;
                if(i<num2) {
                    System.out.print(i + "+");
                }
                else {
//                    System.out.println(i);
           }
                System.out.print(sum);

            }

        }
        else {
            System.out.println("invalid number ");
        }
    }
}
