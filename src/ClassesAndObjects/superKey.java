package ClassesAndObjects;

public class superKey {
    public static void main(String[] args) {
//        Wj w1 = new Wj();
//        w1.print();
//        We w2 = new We();
//        w2.print();
    }
}

class Wj {
    int roll = 13;
    String name = "ergnk";

    void print(String name, int roll){
        System.out.println(name +" "+ roll);
    }
}

class We extends Wj {
    We() {
        // child constructor
        super(); // calls parent default constructor
    }

    void print() {
        // accessing parent variables
        System.out.println(super.name + " " + super.roll);
    }
}
//
//
//class Wj {
//    int roll;
//    String name;
//
//    Wj(String name, int roll) {
//        this.name = name;
//        this.roll = roll;
//    }
//}
//
//class We extends Wj {
//    We(String name, int roll) {
//        super(name, roll);
//    }
//
//    void print() {
//        System.out.println(super.name + " " + super.roll);
//    }
//}