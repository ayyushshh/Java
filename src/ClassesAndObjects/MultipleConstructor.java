package ClassesAndObjects;
//this is how multiple constructor work
//if you want java too creates its default constructor so you have to delete all constructor
//and in java the phenomenon where you create multiple obj so to java run which constructor run on which input this is constructor overloading
//constructor overloading is an example of polymorphism (multiple function which has same name)

public class MultipleConstructor {
    public static void main(String[] args) {
        Stu s1 = new Stu();
        Stu s2 = new Stu("ayush");
        Stu s3 = new Stu(23);
        Stu s4 = new Stu("yush", 34);
        System.out.println(s4.name);
        System.out.println(s4.roll);
    }
}

class Stu{
    String name;
    int roll;

    Stu(String name, int roll){
        this.name = name;
        this.roll = roll;
    }
    Stu(){
        System.out.println("Please provide name or roll");
    }
    Stu(String name){
        this.name = name;
    }
    Stu(int roll){
        this.roll = roll;
    }
}