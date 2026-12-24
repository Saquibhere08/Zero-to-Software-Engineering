package JavaProgramming.oop;

//Multi-Level Inheritance
public class puppy extends Dog {
    void weep(){
        System.out.println("Weeping...");
    }
    public static void main(String[] args) {
        puppy p =new puppy();
        p.weep();
    }
}
