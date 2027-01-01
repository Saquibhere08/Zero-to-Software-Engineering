package JavaProgramming.arraylist;

import java.util.ArrayList;
import java.util.Iterator;
//ArrayList Traversal
public class iteratorMethod {
    public static void main(String[] args) {
        ArrayList<String> al=new ArrayList<String>();
        al.add("gfg");
        al.add("ide");
        al.add("courses");
        //using iterator
        Iterator it=al.iterator();
        while(it.hasNext()){
            System.out.println(it.next()+" ");
        }
    }
}
