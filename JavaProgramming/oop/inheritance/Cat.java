package JavaProgramming.oop.inheritance;
//Single Inheritance
public class Cat extends Animal{ //Hierarchical inheritance
    void meow(){
        System.out.println("Meowwww!");
    }
    //method overriding
    @Override
    void sound(){
        System.out.println("Cat Sounds...");
    }
    public static void main(String[] args) {
        Cat c=new Cat();
        c.eat();
        c.sleep();
        c.meow();
    }
}
