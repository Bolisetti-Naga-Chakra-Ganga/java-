class Calculator
{
    int a;
    // methods
    public int add(int n1, int n2, int n3)
    {
        return n1+n2+n3;
    }
    public int add(int n1, int n2)
    {
        return n1+n2;
    }
    public double add(int n1, double n2)
    {
        return n1+n2;
    }
}

public class Oops {
    public static void main(String[] args) {
        int num1=14;
        int num2=5;
        int num3=19;
        double num4= 5;

        Calculator calc=new Calculator(); // obj creation: 'calc' -> is an obj of calculator type
        int res1=calc.add(num1, num2, num3);
        int res2=calc.add(num1, num2);
        double res3=calc.add(num1, num4);
        System.out.println(res1);
        System.out.println(res2);
        System.out.println(res3);
        
    }
}
