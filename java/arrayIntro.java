import java.util. Scanner;
public class arrayIntro {
    public static void main(String[] args) {
        /* 
        // method-1
        int[] myArr= new int[10];
        myArr[0]=12;
        myArr[1]=16;
        myArr[2]=56;
        System.out.println(myArr[1]);

        // method-2
        int [] arr={1, 23, 45, 6, 7, 2, 43, 4, 3, 56};
        // System.out.println(arr[0]);
        // System.out.println(arr[1]);
        // System.out.println(arr[2]);
        // System.out.println(arr[3]);
        // System.out.println(arr[4]);
        int n= arr.length;
        // System.out.println(n);
        for (int i=0; i<n; i++){
            System.out.print(arr[i]+" ");
        }*/
        


        // 
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter The Range");
        int n= sc. nextInt();
        int[] newArr= new int[n];
        for (int i=0; i<n; i++ ){
            newArr[i]= sc.nextInt();
        }
        for (int i=0; i<n; i++ ){
            System.out.print(newArr[i]+ " ");
        }
    }
}
