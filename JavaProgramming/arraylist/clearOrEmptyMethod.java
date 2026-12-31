package JavaProgramming.arraylist;

import java.util.ArrayList;

public class clearOrEmptyMethod {
    public static void main(String[] args) {
        ArrayList<Integer> al=new ArrayList<>();

        for (int i = 0; i < 10; i++) {
            al.add(i);
        }
        System.out.println(al);
        System.out.println(al.isEmpty());   //isEmpty() - checks if the list has values or not, and returns a boolean value

        System.out.println();

        al.clear(); //clear() - it cleans the list and remove all the values making it a null list
        System.out.println(al);
        System.out.println(al.isEmpty());
    }
}
