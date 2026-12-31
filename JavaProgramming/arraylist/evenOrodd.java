package JavaProgramming.arraylist;

import java.util.ArrayList;

public class evenOrodd {
    public static void main(String[] args) {
        ArrayList<Integer> list=new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        list.add(6);
        System.out.println(list);
        System.out.println("output: "+evenOdd(list));

    }
    public static ArrayList<ArrayList<Integer>> evenOdd(ArrayList<Integer> list){
        int n=list.size(),i;
        ArrayList<ArrayList<Integer>> li=new ArrayList<>();
        li.add(new ArrayList<>());
        li.add(new ArrayList<>());

        for(i = 0;i < n; i++){
            if(list.get(i)%2==0){
                li.get(0).add(list.get(i));
            }     
            else{
                li.get(1).add(list.get(i));
            }
               
            
        }
        return li;
    }
}

/*
Problem: Separate Even and Odd Numbers

You are given an ArrayList of integers. Return an ArrayList containing two ArrayLists:

The first inner list should contain all the even numbers.
The second inner list should contain all the odd numbers.
For example, given [1, 2, 3, 4, 5], return [[2, 4], [1, 3, 5]].


*/