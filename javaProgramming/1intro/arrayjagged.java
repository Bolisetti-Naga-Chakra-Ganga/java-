public class arrayjagged {
    public static void main(String[] args) {
        int arr2[][]=new int[3][]; // jagged arrays 
        arr2[0]= new int[3];
        arr2[1]= new int[5];
        arr2[2]= new int[4];

        for (int i=0; i<3; i++){
            for (int j=0; j<arr2[i].length; j++){
                arr2[i][j]= (int)(Math. random()* 10);
            }
        }

        for (int n[]: arr2){
            for(int m: n)
            {
                System.out.print(m+ " " );
            }
            System.out.println();
        }
    }
}
