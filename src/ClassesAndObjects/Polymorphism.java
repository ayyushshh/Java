package ClassesAndObjects;

public class Polymorphism {
    public static void main(String[] args) {
        Calculator c = new Calculator();
        System.out.println(c.sum(23, 45));
        System.out.println(c.sum((float)4.23, (float)788.56));
        System.out.println(c.sum(3445, 555, 5224));
        Animals a = new Animals();
        a.eat();
        Deer d = new Deer();
        d.eat();
    }
}

//this is an example of method override bsc parent and child contain same name function whenever overrides happen
//the constructor for an object which has been created that will run first when both child and parent have same function
class Animals {
    void eat(){
        System.out.println("eats everything");
    }
}
class Deer extends Animals{
    void eat(){
        System.out.println("eats grass");
    }
}

//this is an example of function overloading/ method overloading

class Calculator{
    int sum(int a, int b){
        return a+b;
    }
    float sum(float a, float b){
        return a+b;
    }
    int sum(int a, int b, int c){
        return a+b+c;
    }
}