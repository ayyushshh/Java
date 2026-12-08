package ClassesAndObjects;
//in c++ there is function to implement multiple inheritance and but in java we have to manually implements it using interface

public class multipleInheritance {
    public static void main(String[] args) {
    Bear b = new Bear();
    b.eat();
    }
}

interface Herbivores{
    void eat();
}

interface Carnivores{
    void eat();
}

class Bear implements Herbivores, Carnivores{
    public void eat(){
        System.out.println("eats grass as well as flesh");
    }
}