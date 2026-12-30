package JavaProgramming.arraylist;

import java.util.ArrayList;
import java.util.List;

public class list {
    public static void main(String[] args){

        // Create a List using ArrayList
        List<String> languages = new ArrayList<>();
        languages.add("Java");
        languages.add("Python");
        languages.add("DSA");
        languages.add("C++");

        for (String language : languages){
            System.out.println(language);
        }
    }
}
