import java.util.Scanner;
public class twoDArray {
    public static void main(String[] args) {

        // method-1
        int[][] myArr= {{ 1,2 },{3, 4}, {5, 6}};
        System.out.println(myArr[0][0]);

        Scanner sc= new Scanner(System.in);

        // method-2
        System.out.println("Enter the value of n");
        int n=sc.nextInt();
        System.out.println("Enter the value of m");
        int m=sc.nextInt();
        int[][] newArr= new int[n][m];
        for(int i=0; i<n; i++){
            for (int j=0; j<m; j++){
                newArr[i][j]= sc.nextInt();
            }
        }
        for(int i=0; i<n; i++){
            for (int j=0; j<m; j++){
                System.out.print(newArr[i][j] +" ");
            }
        }
        System.out.println();

        // hetrogeneous array
    }
}
