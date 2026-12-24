package JavaProgramming.oop;

public class mainExample {
    public static void main(String[] args) {
        DogExample dd=new DogExample();
        dd.breed="Beagale";
        dd.age=20;

        dd.bark();
        System.out.println(dd.breed);
        System.out.println(dd.age);
    }
}
