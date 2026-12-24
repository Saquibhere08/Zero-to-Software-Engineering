package JavaProgramming.oop;
//Constructor Example - Parameterized 
public class Student {
    String name;
    int age;

    //Constructor
    public Student(String name,int age){
        this.name=name;
        this.age=age;
    }

    public static void main(String[] args) {
        Student s=new Student("Saquib", 25);
        System.out.println(s.name+ " "+s.age);
    }
}
