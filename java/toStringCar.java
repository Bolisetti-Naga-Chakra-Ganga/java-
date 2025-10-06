class Car {
    int noOfWheels;
    int noOfDoors;
    // int noOfRoofs;
    int maxSpeed;
    String name;
    String modelNumber;
    String company;

    Car(int noOfWheels, int noOfDoors, int maxSpeed, String name, String modelNumber, String company){
        this.noOfWheels= noOfWheels;
        this.noOfDoors= noOfDoors;
        this.maxSpeed= maxSpeed;
        this.name= name;
        this.modelNumber= modelNumber;
        this.company= company;
    }
    // @Override
    // public String toString() {
    //     // TODO Auto-generated method stub
    //     return "My car Name is "+name;
    // }
    @Override
    /* 
    public String toString() {
        // TODO Auto-generated method stub
        return "Car{"+ "noOfWheels=" + noOfWheels+
        " , noOfDoors=" + noOfDoors+ 
        " , maxSpeed="+  maxSpeed+ 
        " , name="+  name+
        " , modelNumber="+  modelNumber+
        " , company="+  company +'}' ;
    }*/

    // using a string Builder
    public String toString(){
        final StringBuilder sb= new StringBuilder("Car{");
        sb.append("noOfWheels=").append(noOfWheels);
        sb.append("noOfDoors=").append(noOfDoors);
        sb.append(", maxSpeed=").append(maxSpeed);
        sb.append(" , name=").append(name);
        sb.append("  , modelNumber=").append(modelNumber);
        sb.append('}');
        return sb.toString();
    }

}

public class toStringCar {
    public static void main(String[] args) {
        Car swift= new Car(4, 5, 259, "swift", "ASQ427", "TATA" );
        // to String is a default method that every object contains.it provides cls name @ Hashcode. we can overrid it 
        // System.out.println(swift.toString());

        // when we try to print an object the system will call the toString method by default
        System.out.println(swift);
    }
}
