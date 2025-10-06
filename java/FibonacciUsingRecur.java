public class FibonacciUsingRecur {
    public static void main(String[] args) {
        int n=10;
        int a=0, b=1;
        System.out.print(a +" "+ b);
        fibonacci(a, b, 2, n);
    }

    public static void fibonacci(int a,  int b, int count, int n){
        if (count==n){
            return ;
        }
        int c= a+b;
        System.out.print(" " + c);
        fibonacci( b, c, count+1, n);
    }
}
