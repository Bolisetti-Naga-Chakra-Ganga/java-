//Challenge Question- prob - 3
import java.util.Scanner;
public class PrimeUsingFor {
    public static void main(String[] args) {

        Scanner input= new Scanner(System.in);
        System.out.print("Enter a num : ");
        int n= input.nextInt();
        boolean ans=isValid(n);
        System.out.println(ans); 
    }
    public static boolean isValid(int n){
        for (int i=2; i<n/2; i++){
            if (n%i ==0 ){
                return false;
            }
        }
        return true;
    }
}
