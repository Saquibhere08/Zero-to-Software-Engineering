package JavaProgramming.oop.polymorphism;

//compile-time polymorphism
public class Printer {
    public void print(){
        System.out.println("Hello World!");
    }
    public void print(String name){
        System.out.println("name: "+name);
    }
}
