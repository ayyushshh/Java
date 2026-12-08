package ClassesAndObjects;

public class CopyConstructor {
    public static void main(String[] args) {
        Boys b1 = new Boys("mahatma gandhi" , 56, "bbshgrhsbg");
        b1.marks[0] = 89;
        b1.marks[1] = 100;
        b1.marks[2] = 90;

        Boys b2 = new Boys(b1);
        b2.password = "bwhebg";
        System.out.println(b2.name);
        System.out.println(b2.roll);
        System.out.println(b2.password);
        b1.marks[2] = 88;
        for (int i=0; i<3; i++){
            System.out.println(b2.marks[i]);
        }
    }
}

class Boys{
    String name;
    int roll;
    String password;
    int[] marks;
    // This is an example of shallow copy(shallow copy constructor)
//    Boys(Boys b1){ // this is an example of copy constructor here b1 ke properties ko b1 ke properties me is constructor ne copy kr diya
//        this.name = b1.name;
//        this.roll = b1.roll;
//        marks = new int[3];
//        this.marks = b1.marks;//here whole array doesn't copy but only reference is copied
//    }

    //deep copy constructor
    Boys (Boys b1){
        this.marks = new int[3];
        this.name = b1.name;
        this.roll = b1.roll;
        for (int i=0; i<marks.length; i++){
            this.marks[i] = b1.marks[i];
        }
    }

    Boys(String name, int roll, String password){
        marks = new int[3];
        this.name = name;
        this.roll = roll;
        this.password = password;
        this.marks = marks;
    }
}