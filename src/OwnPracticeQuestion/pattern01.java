package OwnPracticeQuestion;

import java.util.Scanner;

public class pattern01 {
    static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the num: ");
        int n=sc.nextInt();
        for(int i=1;i<=n;i++){
            for(int j=1;j<=n;j++){
                System.out.print("* ");

            }
            System.out.println( );
        }
    }
}
