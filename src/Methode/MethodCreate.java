package Methode;

import com.sun.security.jgss.GSSUtil;

public class MethodCreate {
    static void main(String[] args) {
        Babu sc=new Babu();
        sc.test1();
        sc.test2(19);

        sc.test3();
        System.out.println( sc.test4(10,23));




    }
}

class Babu{
    //No parameter, No return

    public void test1(){
        System.out.println("I m the best ");
    }

    //parameter,No return
    public void test2(int a){
        System.out.println("this is number");

    }

    //No parameter,return
    public int test3(){
        System.out.println("sommething");
        return 100;
    }

    //parameter,return
    public int test4(int a,int b ){
        System.out.println("WOW");
        return a+b;
    }
}
