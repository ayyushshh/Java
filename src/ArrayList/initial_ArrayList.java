package ArrayList;
import java.util.ArrayList;
import java.util.Collections;

public class initial_ArrayList {
    public static void main(String[] args) {
        ArrayList<Integer> arr = new ArrayList<>();
        ArrayList<Double> arr2 = new ArrayList<>();
        ArrayList<Character> arr4 = new ArrayList<>();
        // this is how we add data in arraylist the value will be added from backward
        arr.add(34);
        arr.add(241);
        arr.add(95);
        // this will in between the element and other ele will be moved backward
        arr.add(3, 23);
        arr.add(24);
        arr.add(3);
        int n = arr.size();
        // for getting the value we use .get()
        System.out.println(arr.get(3));
        System.out.println(arr.get(2));
        System.out.println(arr.get(5));
        // for setting the value of some random element
        arr.set(2, 33);
        System.out.println(arr.get(2));
        //for printing the whole array we cannot write whole loop or foreach but behind the scene whole loop is working
        System.out.println(arr);
        // we can run the loop also
        for (Integer integer : arr) {
            System.out.print(integer + " ");
        }
        //to remove an element we do
        arr.remove(n-1);
        arr.removeLast();
        // reverse an arraylist
        Collections.reverse(arr);
        System.out.println(arr);
    }
}
