public class StringClass {
    public static void main(String[] args) {

        // String formatting 
        /* 
        String name= "sandeep";
        int marks=45;
        // every time when we use "+" new string will be created, and memory will be usded, which causes memory wstage
        // System.out.println("Hello "+ name + ", your marks are: " + 45);

        // to avoid the memory wastage we use printf
        System.out.printf("Hello %s, your marks are: %d ", name, marks);
        System.out.println();
        // used to add extra spaces before the string
        System.out.printf("Hello %15s, your marks are: %d ", name, marks);
        System.out.println();
        // used to add extra spaces after the string
        System.out.printf("Hello %-15s, your marks are: %d ", name, marks);
        System.out.println();
        // to convert to UPPER CASE 
        System.out.printf("Hello %S, your marks are: %d ", name, marks);
        */

        // INTEGER
        System.out.printf("the num is : %d", 123457890);
        System.out.println();
        // to add spaces in front of the num
        System.out.printf("the num is : %,15d", 123457890);
        System.out.println();
        // "+" :--> to add + infront of the num
        System.out.printf("the num is : %+,15d", 123457890);
        System.out.println();
        // "-" :--> to add spaces at the end
        System.out.printf("the num is : %-+,15d", 123457890);
        System.out.println();
        // to add 0's in front of the num
        System.out.printf("the num is : %0,15d", 123457890);

    }
}
