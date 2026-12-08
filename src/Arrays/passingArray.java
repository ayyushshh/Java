package Arrays;

public class passingArray {
    public static void update(int[] marks){
        for (int i=0; i<marks.length; i++){
            marks[i] += 1;
        }
    }
    public static void main(String[] args) {
        int[] marks = {23,45,22};
        update(marks);
        for (int mark : marks) {
            System.out.println(mark);
        }
//        for (int i = 0; i < marks.length; i++)
//        {System.out.println(marks[i]);}
    }
}
