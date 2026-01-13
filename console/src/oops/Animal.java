package oops;

public abstract class Animal {
    int noOfLeg;
    boolean hasTails;
    int livingYears;
    Animal(int legs,boolean hasTails,int livingYears){
        noOfLeg=legs;
        this.hasTails=hasTails;
        this.livingYears=livingYears;

    }
   abstract void eat();
    abstract void walk();
  abstract void sleep();
}
