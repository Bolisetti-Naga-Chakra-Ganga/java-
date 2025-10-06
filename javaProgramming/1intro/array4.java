class Student{
    int rollNo;
    String name;
    int marks;
}
public class array4 {
    public static void main(String[] args) {
        Student s1= new Student();
        s1.rollNo=1;
        s1.name="Akash";
        s1.marks= 98;

        Student s2= new Student();
        s2.rollNo=2;
        s2.name="Snigdhu";
        s2.marks= 97;

        Student s3= new Student();
        s3.rollNo=3;
        s3.name="Prem";
        s3.marks= 57;
        
        Student s4= new Student();
        s4.rollNo=4;
        s4.name="Tharun";
        s4.marks= 76;

        Student students[]= new Student[4];
        students[0]=s1;
        students[1]=s2;
        students[2]=s3;
        students[3]=s4;

        // 
        // for(int i=0; i<students.length;i++){
        //     System.out.println(students[i]. rollNo+". " +students[i].name +" : "+ students[i].marks);
        // }

        // for each/ enhanced for loop
        for(Student  st : students){
            System.out.println(st. rollNo+". " +st.name +" : "+ st.marks);
        }

    }
}
