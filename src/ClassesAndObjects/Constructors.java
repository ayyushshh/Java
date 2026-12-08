package ClassesAndObjects;
//A constructor is a special method used to initialize objects when they are created. It saves you from writing multiple
// setter calls and ensures the object starts with meaningful values.
public class Constructors {
    public static void main(String[] args){//this is an ex of parameterized constructor
        //this is parameterized constructor
        Students s1 = new Students("ayush", 123);//this is an object or instance (object is also called instance)
        System.out.println(s1.name);
        //creating 2nd obj and this is copy constructor
        Students s2 = new Students(s1);
        System.out.println(s2.name + " "+s2.roll);
    }
}
//here we created our first constructor so there is a question previously we were not creating constructor how it works
//so the answer is java creates a default constructor when we did not initialize

//why to use constructor
//Convenience → You can set values at the time of object creation instead of calling setters one by one.
//Encapsulation → Ensures that an object is always created in a valid state (e.g., no null values).
//
//Readability → Code is cleaner and easier to understand.
//
//Overloading → You can have multiple constructors with different parameters for flexibility.

class Students{
    String name;//this is a properties
    int roll;

    Students( String name, int roll){//this is a function which is a constructor and String name is an initial value
        // (this is a function or methods both function and methods are same)
        this.name = name;
        this.roll = roll;
//        System.out.println("constructor is called...);
    }
    Students(Students newObj){
        this.name = newObj.name;
        this.roll = newObj.roll;
    }

}
