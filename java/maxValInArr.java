import java.util.Scanner;
public class maxValInArr {
    public static void main(String[] args) {
        Scanner input= new Scanner(System.in);
        int[] num={1200, 34, 12, 35, 46, 67 ,898, 56,45, 567};
        int max=Integer.MIN_VALUE;
        for(int i: num){
            if (i>max){
                max= i;
            }
        }
        System.out.println(max);
    }
}
