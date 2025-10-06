// challenge - prob- 3
import java.util.Scanner;
public class MultiplicationTable {
    public static void main(String[] args) {
        Scanner input= new Scanner(System.in);
        System.out.println("Enter the num");
        int n= input.nextInt();
        for (int i=0; i<=20; i++){
            System.out.println(n+ " X " + i + " = " + i*n);
        }
    }
}
