package ClassesAndObjects;

public class staticFunc {
    public static void main(String[] args) {
        Stud s1 = new Stud();
        s1.setRoll_no(12);
        s1.setName("asbhug");
        System.out.println(s1.getName());
        s1.school_name = "4u3b";
        System.out.println(s1.school_name);
        Stud s2 = new Stud();
        System.out.println(s2.school_name);
    }
}

class Stud{
    static int returnPercentage(int maths, int science, int english){
        return (maths+science+english)/3;
    }
    String name;
    int roll_no;
    static String school_name;
    //getter and setter
    void setName(String name){
        this.name = name;
    }
    String getName(){
        return this.name;
    }
    void setRoll_no(int roll_no){
        this.roll_no = roll_no;
    }
    int getRoll_no(){
        return this.roll_no;
    }
}
