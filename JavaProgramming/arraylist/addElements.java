package JavaProgramming.arraylist;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

public class addElements {
     public static void main(String[] args) {
        List<Integer> list=new ArrayList<>();

        //add elements
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        System.out.println(list);

        ListIterator li=list.listIterator();
        while(li.hasNext()){
            li.add(0);
            li.next();
        }
        System.out.println(list);
    }
}
