package JavaProgramming.oop.polymorphism;

public class polymorphismHomework {
    static void print(String str){
        System.out.println("String method called");
    }
    static void print(Object obj){
        System.out.println("Object method called");
    }

    public static void main(String[] args) {
        print(null);
    }
}
