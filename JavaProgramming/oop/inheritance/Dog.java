package JavaProgramming.oop.inheritance;
//Single Inheritance
public class Dog extends Animal{// Hierarchical inheritance
    void bark(){
        System.out.println("Woof!");
    }
    //Method overriding
    @Override
    void sound(){
        System.out.println("Dog sounds");
    }
    public static void main(String[] args) {
        Dog d=new Dog();
        d.eat();
        d.sleep();
        d.bark();
    }
}
