package JavaProgramming.arraylist;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

public class backwardTraversal {
    public static void main(String[] args) {
        List<Integer> list=new ArrayList<Integer>();

        //add elements
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);

        ListIterator li=list.listIterator(list.size());
        while (li.hasPrevious()) {
            System.out.println(li.previous());
        }
    }
    
}
