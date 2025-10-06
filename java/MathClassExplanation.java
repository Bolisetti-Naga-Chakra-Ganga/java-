public class MathClassExplanation {
    public static void main(String[] args) {
        /* 

        // converts to positive if given is negative
        System.out.println(Math.abs(-4556));

        // round up to next value
        System.out.println(Math.ceil(5.07));

        // round down 
        System.out.println(Math.floor(5.7));

        // round to nearesr integer
        System.out.println(Math.round(5.7)); // nearest is 6
        System.out.println(Math.round(5.07)); // nearest is 5

        System.out.println(Math.sqrt(16));
        */


        System.out.println(Math.random());
        for (int i=0; i<10; i++){
            double randomNum= Math.round(Math.random()*100);
            System.out.println((randomNum));
        }
        
    }
}