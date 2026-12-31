package JavaProgramming.arraylist;

import java.util.ArrayList;

public class addMethod {
    public static void main(String[] args) {
        ArrayList<String> list=new ArrayList<>();
        list.add("Java");
        list.add("OOP");
        list.add("Ruby");
        list.add("Python");

        System.out.println("List: "+list);
        list.add(1,"C++");
        System.out.println("Updated List: "+list);
    }
}
