package ClassesAndObjects;

public class Abstraction {
    public static void main(String[] args) {
        //cannot implement any object of that class which is abstract
//        Horse h = new Horse();
//        h.eat();
//        h.walk();
//        Hen he = new Hen();
//        h.eat();
//        h.walk();
        //example of constructor call everytime parents constructor will print first then child
        Mustang must = new Mustang();
    }
}

abstract class A{
    A(){
        System.out.println("Animal call");
    }

    void eat(){
        System.out.println("All animal can eat");
    }
    //abstract method are those which does not have any implementation mtlb unme kuch likha n ho
    //but there child can implement basic of their needs and it is necessary to implement the walk function for any child who is extending class A
    abstract void walk();
}

//let implement their child
class Horse extends A{
    Horse(){
        System.out.println("horse call");
    }

    void walk(){
        System.out.println("can walk on 4 legs");
    }
}

class Mustang extends Horse{
    Mustang(){
        System.out.println("mustang call");
    }
}

class Hen{
    void walk(){
        System.out.println("can walk on 2 legs");
    }
}