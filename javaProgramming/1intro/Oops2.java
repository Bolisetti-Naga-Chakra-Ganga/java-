class Computer{
    public void playMusic(){
        System.out.println("Music playing....");
    }
    public String getMeAPen(int cost)
    {
        if (cost>= 10){
            return "pen";
        }
        return "Money is not sufficient";
    }
    public String getMeAPen(int cost, int quantity)
    {
        return "ding pens";
    }
}

public class Oops2 {
    public static void main(String[] args) {
        Computer com= new Computer();
        com.playMusic();
        String str= com.getMeAPen(8);
        System.out.println(str);

    }
}
