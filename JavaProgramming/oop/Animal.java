package JavaProgramming.oop;

public class Animal {
    void sound(){
        System.out.println("Animal make a sound");
    }
}
class Dog extends Animal{
    @Override
    void sound(){
        System.out.println("Dog Barks");
 }
 
}
