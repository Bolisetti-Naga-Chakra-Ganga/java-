import java.util.Scanner;
public class ThirdChallRecursion {
    public static void main(String[] args) {
        Scanner input= new Scanner(System.in);
        System.out.println("enter the password");
        String password = input.nextLine();
        passwordChecker(password, 0);
    }

    public static void passwordChecker(String password, int count){
        if (count == 5){
            System.out.println("try again after some time");
            return;
        }
        System.out.println("Enter your password for verification");
        Scanner input= new Scanner(System.in);
        String pswrd= input.nextLine();
        if(password.equals(pswrd)){
            System.out.println("Entered Correct password");
            return;
        }
        else{
            System.out.print("incorrect password. ");
            count++;
            passwordChecker(password, count);
        }   
    } 
}
