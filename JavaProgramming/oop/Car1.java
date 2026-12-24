package JavaProgramming.oop;
//Constructor - Default
public class Car1 {
    String brand;
    int speed;

    public static void main(String[] args) {
        Car1 cc=new Car1(); //Default Constructor
        System.out.println(cc.brand + " " + cc.speed);
    }
}
