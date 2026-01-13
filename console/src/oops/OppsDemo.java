package oops;

public class OppsDemo {
    int i=0;
    float j=10.0f;
    public static void main(String[] args) {
        OppsDemo demo=new OppsDemo()();
//        demo.i=15;
        demo.i=(int)demo.j;
        Cat cat=new Cat();
        Dog dog=new Dog();
        Animal catAnimal=new Cat();
        Cat animalCat= (cat)new Animal();


//        EncapsulationExample encapsulationExample=new EncapsulationExample();
//        encapsulationExample.name="";
    }
}
