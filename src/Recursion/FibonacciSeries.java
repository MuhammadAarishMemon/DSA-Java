package Recursion;

public class FibonacciSeries {

    //without recursion
    public static void fibw (int n){

        int a = 0, b = 1;
        for(int i = 0; i <= n; i++){
            System.out.print(a + " ");
            int c = a + b;
            a = b;
            b = c;
        }
    }



    public static int fib(int n){ // with recursion
        if(n <= 1){
            return n;
        }
        return fib(n-1) + fib(n-2);
    }

    public static void main(String[] args){
        long SystemTime=System.currentTimeMillis();
        System.out.println("SystemTime"+SystemTime);
        for(int i = 0; i <= 10; i++){
            System.out.print(fib(i) + " ");
        }
        long currentTime= System.currentTimeMillis();
        long recursiveTime=currentTime-SystemTime;
        System.out.println("Recursive time: "+recursiveTime);

        SystemTime=System.currentTimeMillis();
        fibw(10);
        currentTime= System.currentTimeMillis();
        long simpTime=currentTime-SystemTime;
        System.out.println("Simple time: "+simpTime);



    }
}
