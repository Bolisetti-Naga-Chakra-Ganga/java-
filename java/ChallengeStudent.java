//Challenge 70 to 76---> prob- 70, 71, 72
class Student{
    String name;
    int rollNo;
    char section;
    int rank;
    Student(String name, int rollNo, char sect, int rank){
        this.name= name;
        this.rollNo= rollNo;
        this.section= sect;
        this.rank= rank;
    }
    @Override
    public String toString() {
        StringBuilder sb= new StringBuilder("Student{");
        sb.append("Name is-> ").append(name);
        sb.append(", RollNo is-> ").append(rollNo);
        sb.append(", Section is -> ").append(section);
        sb.append('}');
        return sb.toString();
    }
}
class Circle{
    double radius;
    Circle(double radius){
        this.radius= radius;
    }

    double getArea(){
        return Math.PI* Math.pow(radius, 2);
    }
    double getCircumf(){
        return Math.PI* radius* 2;
    }
    @Override
    public String toString() {
        return "Circle Props: Circumference in mm: "+ getCircumf()+", area in mm2: "+getArea();
    }
}
public class ChallengeStudent {
    public static void main(String[] args) {
        Student stud= new Student("Kiran", 27, 'D', 56);
        // System.out.println(stud.toString());
        // prob 71
        /*
        // System.out.printf("%S and %S", "sudha", "sagar");
        String firstName= "Kim";
        String secondName= "jam";
        String fullName= firstName.concat(" ").concat(secondName);
        System.out.println(fullName.toUpperCase());
        */

        

         
        // Prob -> 72
        /*
        // System.out.println("Enter the radius pf the circle");
        double rad=5.23;
        double area= Math.PI* rad* rad;
        double circumference= Math.PI * 2*rad;
        System.out.printf("Area id %f And the Circumference is %f ", area, circumference);
        */

        /*
        // using class and toString method
        Circle circle= new Circle(5.7);
        System.out.println(circle);
        */

        
        //Prob- 73
        
        for (int i=0; i<20; i++){
            double randomNum= Math.random()*6;
            System.out.println((int)Math.ceil(randomNum));
        }

        /* 
        // Prob- 75
        String[] names= {"pavan", "saketh", "srinivas", "sai teja", "rachith", "satya narayana", "shannu"};
        StringBuilder finString= new StringBuilder("");
        for(String name: names){
            finString.append(name).append(" ");
        }
        System.out.println(finString);
        */
    }
}
