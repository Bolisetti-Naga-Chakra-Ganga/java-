import java.util.Scanner;
public class challeng {
    public static void main(String[] args) {
        Scanner sc= new Scanner (System.in);
        System.out.println(" Enter the num");
        int num= sc.nextInt();

        /*
        int sum= oddSum(num);
        System.out.println(sum);
        */

        /* 
        // factorial
        int fact= factorial(num);
        System.out.println(fact);
        */

        // sum of the digts
        int ans= sumOfDigits(num);
        System.out.println(ans);

    }
    public static int oddSum(int num){
        int sum=0;
        int count=1;
        while (count< num){
            sum+=count;
            count+=2;
        }
        return sum;
    }
    public static int factorial(int num){
        if (num==0 || num==1){
            return 0;
        }
        int i= 2;
        int fact=1;
        while(i<=num){
            fact= fact*i;
            i++;
        }
        return fact;
    }
    public static int sumOfDigits(int num){
        int sum=0;
        int rem=0;
        while(num!=0){
            rem= num%10;
            sum+=rem;
            num=num/10;
        }
        return sum;
    }
}
