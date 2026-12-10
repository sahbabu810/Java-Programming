package OwnPracticeQuestion;

public class Even1to50 {
    static void main(String[] args) {
//        for(int i=2;i<=50; i+=2){
//            System.out.print(i+ " ");  --->This approach is better than second approach
//
        for(int i=1;i<=50; i++){
            if(i%2==0){
                System.out.println(i);
            }

        }
    }
}
