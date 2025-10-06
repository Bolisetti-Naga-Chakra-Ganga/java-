import java.util.Scanner;
public class functions {
    public static void main(String[] args) {
        int n= greeting();
        System.out.println(n);
    }
    public static int greeting(){
        // System.out.println("Good Morning");
        System.out.println("Enter the Number");
        Scanner sc= new Scanner(System.in);
        return sc.nextInt();
    }
}
