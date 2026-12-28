package JavaProgramming.abstraction;
//abstraction example
//using abstract class

abstract class Vehicle {
    int no_of_tyres;
    void displayTyres(){
        System.out.println("No. of Tyres: "+no_of_tyres);
    }

    // abstract method
   abstract void start();
}

class Car extends Vehicle{
   
    @Override
    void start(){
    no_of_tyres=4;
    System.out.println("Starts with a Key");
   } 
}

class Scooter extends Vehicle{
    @Override
    void start(){
        no_of_tyres=2;
        System.out.println("Starts with a kick");
    }
}



public class MainAPP {
    public static void main(String[] args) {
        //we cannot create the object of abstract class
        Vehicle car=new Car();
        car.start();
        car.displayTyres();

        System.out.println();

        Vehicle scooter=new Scooter();
        scooter.start();
        scooter.displayTyres();
        
    }
}
