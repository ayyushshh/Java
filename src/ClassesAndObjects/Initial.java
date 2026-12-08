package ClassesAndObjects;
//a basic convention is always start class with capital letter
//for function start with small letter

//Class → Blueprint (Pen, BankAccount, Student)
//
//Object → Instance created from class (p1, ba)
//
//Function/Method → Behavior (setColor, setPassword)
//
//Properties/Fields → Data inside the class (color, tip, accountNumber)

//A convention is like a “good habit” in coding — not mandatory, but strongly recommended. It makes your code look professional, consistent, and easy for others to understand.

public class Initial{
    public static void main(String[] args) {
        Pen p1 = new Pen();// created a pen object which name is p1 and this // Pen()-> is called as a constructor
        // this is an object
        p1.setColor("Blue");
        p1.setTip(5);
        System.out.println("color of pen: " + p1.color+ " thickness of pen: " + p1.tip);
        p1.color = "red";
        System.out.println(p1.color);
        BankAccount ba = new BankAccount();
        ba.setPassword("gwhbkjbgkb");
        ba.accountNumber = 89427;
        ba.username = "ernhj";
        System.out.println(ba.accountNumber);
    }
}

class BankAccount {
    //this public, private are all access modifier
    public int accountNumber;
    public String username;
    private String password;

    public void setPassword(String pass){
        password = pass;
    }
}

class Pen{
    //properties + function
    String color;//this is a properties
    int tip;

    void setColor(String newColor){
        color = newColor;
    }
    void setTip(int newThickness){
        tip = newThickness;
    }
}

class Student{
    //these are attributes
    String name;
    int age;
    String city;
    String[] hobbies;

    void setName(String newName){
        name = newName;
    }
    void setAge(int newAge){
        age = newAge;
    }
    void setCity(String newCity){
        city = newCity;
    }
    void setHobbies(String[] newHobbies){
        hobbies = newHobbies;
    }
}