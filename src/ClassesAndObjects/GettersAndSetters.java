package ClassesAndObjects;

public class GettersAndSetters {
    public static void main(String[] args) {
        //this is how we use getter and setter
        Pencil p2 = new Pencil();// this is an object
        p2.setShade("black");//setting a function with value
        p2.setThickness(4);
        System.out.println(p2.getShade());//getting a function with value
        System.out.println(p2.getThickness());
    }
}
//one use case of this is when the argument is same as the properties name then this keyboard is used
//Without this, you’d need to rename the parameter (e.g., newShade) to avoid ambiguity.

class Pencil{
    private String shade;//this is properties
    private int thickness;

    String getShade(){
        return shade;//we can write this.shade too
    }
    int getThickness(){
        return this.thickness;
    }
    void setShade(String shade){//here is the example of the this.properties
        this.shade = shade;//but here if we not write this here we have to change the name of parameter which accept the arguments
    }
    void setThickness(int thickness){
        this.thickness = thickness;
    }
}