package JavaProgramming.oop.polymorphism;

//compile-time polymorphism
public class Printer {
    //case1
    public void print(){
        System.out.println("Hello World!");
    }
    //case2
    public void print(String name){
        System.out.println("name: "+name);
    }
    //case3
    public void print(Double value){
        System.out.println(value);
    }
    //case4
    public void print(String name,Double value){
        System.out.println(name+value);
    }
    //case5
    public void print(Double value, String name){
        System.out.println(value+name);
    }
}
