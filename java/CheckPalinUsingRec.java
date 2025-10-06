//Challenge Prob - 11
import java.util.Scanner;
public class CheckPalinUsingRec {
    public static void main(String[] args) {
        Scanner input= new Scanner(System.in);
        System.out.println();
        System.out.println("Enter your name: ");
        String str= input.nextLine();
        System.out.println("Your string is "+ (isPalindrome(str)?"palindrome" : "Not palindrome"));
    }
    public static boolean isPalindrome(String name){
        if (name.length()<=1){
            return true;
        }
        int lastIndex= name.length()-1;
        if (name.charAt(0) != name.charAt(lastIndex)){
            return false;
        }
        // in sub string method first position will be included, and last position wont be included
        String str= name.substring(1, lastIndex);
        return isPalindrome(str);
    }
}
