//Challenge - Prob- 6, 7, 8
import java.util.Scanner;
public class NoOfOccurances {
    public static void main(String[] args) {
        Scanner input= new Scanner(System.in);
        /* 
        int[] nums= {12, 45, 35, 57, 21, 12, 45, 67, 12, 33, 33, 45, 12};
        System.out.println("Enter a num ");
        int val= input.nextInt();
        int count=0;
        for (int i: nums){
            if (i == val){
                count++;
            }
        }
        System.out.println(count);
        */

        exitOnExitUsingBreak();

    }
    public static void exitOnExitUsingBreak(){
        Scanner input= new Scanner(System.in);
        while(true){
            System.out.println("Enter the word");
            String command= input.nextLine();
            // if(command.equals("exit") ){
            //     break;
            // }
            
            // To ignore the case
            if (command.equalsIgnoreCase("Exit")){
                break;
            }
        }
        System.out.println("succesfully Exited");
    }
}
