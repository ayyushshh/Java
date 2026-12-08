package ArrayList;

import java.util.ArrayList;
import java.util.Arrays;


public class Adding_one_to_last {
    public static void main(String[] args) {
        ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(9, 9, 9, 9));
        ArrayList<Integer> newArr = new ArrayList<>();
        int carry = 1;
        int n = arr.size()-1;
        if(arr.get(n) < 9){
            arr.set(n, arr.get(n)+carry);
            return;
        }else {
            for (int i = n; i >= 0; i--) {
                if(arr.get(i)+carry > 9){
                    newArr.set(i, 0);
                }else{
                    newArr.set(i, arr.get(i) + carry);
                    carry=0;
                }
            }
        }
    }
}
