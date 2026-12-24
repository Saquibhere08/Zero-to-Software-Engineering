package JavaProgramming.oop;

//Constructor - No-argument 
public class Car2 {
    String brand;
    int speed;

    //No-argument Constructor
    public Car2(){
        brand="Toyota";
        speed=180;
    }

    public static void main(String[] args) {
        Car2 c=new Car2();
        System.out.println(c.brand+" "+c.speed);
    }
}
