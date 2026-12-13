package JavaProgramming.methods;

import java.util.Scanner;

public class greet {
    public void greetM(String name, int age){
        System.out.println("Hello "+name+" ,you are "+age+" years old");
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.print("Enter Name: ");
        String name=sc.nextLine();

        System.out.print("Age: ");
        int age=sc.nextInt();

        greet greeting=new greet();
        greeting.greetM(name, age);
    }
}
