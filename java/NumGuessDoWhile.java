// Challenge Question- prob - 2
import java.util.Scanner;
public class NumGuessDoWhile {
    public static void main(String[] args) {
        Scanner input= new Scanner(System.in);
        int num= 65;
        int n;
        do{
            System.out.println("Enter the number");
            n= input.nextInt();
        }while(n!=num);
        System.out.println("Successfully guessed");
    }
}
