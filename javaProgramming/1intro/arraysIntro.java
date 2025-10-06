public class arraysIntro {
    public static void main(String[] args) {
        // int nums[]={3, 6, 4, 8, 34, 56,3 };
        // System.out.println(nums[3]);
        int num1= (int)(Math.random()*100);
        System.out.println(num1);
        int arr[][]=new int[3][4];
        int arr2[][]=new int[3][]; // jagged arrays 
        arr2[0]= new int[3];
        arr2[1]= new int[5];
        arr2[2]= new int[4];
        for (int i=0; i<3; i++){
            for (int j=0; j<4; j++){
                arr[i][j]= (int)(Math. random()* 10);
            }
        }
        for (int i=0; i<3; i++){
            for (int j=0; j<4; j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();

        }
        System.out.println();

        // enhanced for loop
        for (int n[]: arr){
            for(int m: n){
                System.out.print(m+" ");
            }
            System.out.println();
        }
    }
}
