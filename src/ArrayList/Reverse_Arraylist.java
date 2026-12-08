package ArrayList;
import java.util.ArrayList;

public class Reverse_Arraylist {
    public static void main(String[] args) {
        ArrayList<Integer> arr = new ArrayList<>();
        arr.add(12);
        arr.add(999);
        arr.add(522);
        arr.add(78);
        arr.add(34);
        int i=0;
        int j=arr.size()-1;
        while(i<j){
            int temp = arr.get(i);
            arr.set(i, arr.get(j));
            arr.set(j, temp);

            i++;
            j--;
        }
        System.out.println(arr);
    }
}
