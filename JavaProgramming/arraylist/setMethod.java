package JavaProgramming.arraylist;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

public class setMethod {
    public static void main(String[] args) {
        List<Integer> list=new ArrayList<>();

        //add elements
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);

        ListIterator li=list.listIterator(list.size());
        while(li.hasPrevious()){
            int x=(Integer)li.previous();
            li.set(x*2);
        }
        System.out.println(list);

    }
}
