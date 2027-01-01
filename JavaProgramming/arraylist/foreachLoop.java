package JavaProgramming.arraylist;

import java.util.ArrayList;
//ArrayList Traversal

public class foreachLoop {
    public static void main(String[] args) {
        ArrayList<String> al=new ArrayList<String>();
        al.add("gfg");
        al.add("ide");
        al.add("courses");

        //using for each loop
        for(String s: al){
            System.out.println(s);
        }
    }
}
