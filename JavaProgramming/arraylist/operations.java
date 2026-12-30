package JavaProgramming.arraylist;

    
import java.util.ArrayList;
import java.util.List;

public class operations {
    public static void main(String[] args) {
        List<String> l=new ArrayList<>();

        //adding
        l.add("Java");
        l.add("Python");
        l.add("Ruby");

        System.out.println("List: "+l);
        
        //set
        l.set(1, "C++");
        System.out.println("After Adding: " + l);

        l.set(2, "JavaScript");
        System.out.println("After Updating: " + l);

        // Remove an element by index
        l.remove(1);
        System.out.println("After Removing: " + l);

        // Check an element
        System.out.println("Contains C++: " + l.contains("C++"));
    }
}


