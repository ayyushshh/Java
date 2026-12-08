package ClassesAndObjects;

public class Inheritance {
    public static void main(String[] args) {
        Fish fish = new Fish();
        fish.Swim();
        fish.eat();
    }
}

//this is an example of single level inheritance
class Animal{
    String color;

    void eat(){
        System.out.println("eating");
    }

    void breathe(){
        System.out.println("breathing");
    }
}

class Fish extends Animal{
    String swim;

    void Swim(){
        System.out.println("swimming in water");
    }
}
//this is an example of multi-level inheritance this wil go in straight path
//class Animal{
//some properties and function
//}
//class mammal extends Animal{
//}
//class doggy extends mammal{
//}

//hierarchical inheritance
//class Animal{
//some properties and function
//}
//class Mammal extends Animal{
//}
//class Birds extends Animal{
//}
//class Fish extends Animal{
//}

//hybrid inheritance
//class Animal{
//some properties and function
//}
//class Mammal extends Animal{
//}
//class Birds extends Animal{
//}
//class Fish extends Animal{
//}
//class Dog extends Mammal{
//}
//class Human extends Mammal{
//}
//class LargeBirds extends Birds{
//}
//class smallBirds extends Birds{
//}
//class Shark extends Fish{
//}
//class Tunas extends Fish{
//}