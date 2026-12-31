package JavaProgramming.arraylist;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

class forwardTraversal{
    public static void main(String[] args) {
        List<Integer> list=new ArrayList<Integer>();

        //add elements
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        
        //traversal using list iterator
        ListIterator<Integer> li= list.listIterator();
        while(li.hasNext()){
            System.out.println("list: "+li.next());
        }
    }
}