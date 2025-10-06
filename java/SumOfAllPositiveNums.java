 // Challenge - Prob - 8,9
import java.util.Scanner;
public class SumOfAllPositiveNums {
    public static void main(String[] args) {
        Scanner input= new Scanner(System.in);
        // int[] arr= {12, 3, 2, -34, 5, -1, -35, 4, -67};
        int[] arr2= {12, 3, 2, 34, 51, 1, 35, 4, 67};
        // int sum=0;
        
        /* 
        for (int i: arr){
            if (i<=0){
                continue;
            }
            sum+=i;
        }
        System.out.println(sum);
        */

        // Prob- 9
        for(int num: arr2){
            if (num%2==1){
                continue;
            }
            System.out.print(num +" ");
        }
    }

}
