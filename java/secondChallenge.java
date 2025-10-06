// 1.sum and average  || 2.number of occurences || 3. maximum and minimum element || 4. check if sorted or not || 5. deleteing an element 
// 6. reverse an array || 7. isPalindrome || 8. merge Two sorted || 9. search in 2-D || 10. Sum And Avg of 2_D || 1. Diagonal Sum
import java.util.Scanner;
public class secondChallenge {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        /* 
        int[] arr= {1, 21, 33, 43, 45 ,46 ,47, 48 };
        int [] arr2= {11, 23, 34, 35, 45, 56, 67};
        */


        /* 
        int sum=average(arr);
        int avg= sum/(arr.length);
        System.out.println("Sum is -> "+sum);
        System.out.println("Average is -> "+avg);
        */

        /* 
        // merge two sorted arrays
        int[] ans=mergeSotred(arr, arr2);
        for(int i: ans){
            System.out.println(i);
        }
        */

        // search in a 2d array
        int[][] twoDArr={{1, 2, 3, 4},{5, 6, 7, 8},{9, 10, 11, 12},{13 ,14, 15, 16}};
        System.out.println("Enter key to be searched in 2-d  array");

        /* 
        int key= sc.nextInt();
        boolean isFound = searchIntwoD(twoDArr, key);
        System.out.println(isFound);
        if (isFound){
            System.out.println("Found");
        }
        else{
            System.out.println("Not Found");
        }
        */

        /* 
        // Sum and Average of a two Array
        int sum= sumAndAverage(twoDArr);
        System.out.println("Sum is -> "+sum);
        int n= twoDArr.length*(twoDArr[0].length);
        double avg= sum/n;
        System.out.println("Average-> "+avg);
        */

        // Diagonal Sum
        int diaSum= diagonalSum(twoDArr);
        System.out.println(diaSum);
    }

    // average and sum 
    public static int average(int[] arr){
        int sum=0;
        for(int i=0; i<arr.length; i++){
            sum+=arr[i];   
        }
        return sum;
    }

    // Merge Two Sorted Arrays
    public static int[] mergeSotred(int[] arr1, int[] arr2){
        int n= arr1.length+ arr2.length;
        int[] ans= new int[n];
        int i=0, j=0, k=0;
        while(i<arr1.length || j< arr2.length){
            if (j== arr2.length || (i< arr1.length && arr1[i]<= arr2[j])){
                ans[k++]= arr1[i++];
            }
            else{
                ans[k++]= arr2[j++];
            }
        }
        return ans;
    }

    // to find an element
    public static boolean searchIntwoD(int[][] arr, int key){
        for (int[] i: arr){
            for (int j:i){
                if (j==key){
                    return  true;
                }
            }
        }
        return false;
    }

    // 
    public static int sumAndAverage(int[][] arr){
        int sum=0;
        for (int[] i: arr){
            for (int j:i){
                sum+=j;
            }
        }
        return sum;
    }

    // to find the Diagonal Sum
    public static int diagonalSum(int[][] twoDArr){
        int diaSum=0;
        int n= twoDArr.length-1;
        for(int i=0;i<=n; i++){
            diaSum+=twoDArr[i][i]+twoDArr[i][n-i];
        }
        return diaSum;
    }
}
