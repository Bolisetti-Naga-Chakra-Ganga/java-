import java.util.Scanner;

class GuessingGame{
    int random;
    GuessingGame(){
        random= (int)Math.ceil(Math.random()*100);
    }
    public void guessNum(){
        Scanner sc= new Scanner(System.in);
        int num;
        System.out.println(random);
        do{
            System.out.println("Enter the num between 1 to 100");
            num= sc.nextInt();

        }while(num!=random);
        System.out.println("entered the correct Num");
    }
}
public class GuessTheNum {
    public static void main(String[] args) {
        GuessingGame guess= new GuessingGame();
        guess.guessNum();
    }
}
