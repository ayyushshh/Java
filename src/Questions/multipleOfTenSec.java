//use of continue
package Questions;

public class multipleOfTenSec {
    public static void main(String[] args) {
        for(int i = 0; i <= 50 ; i++){
            if(i % 10 == 0){
                continue;
            }
            System.out.print(" " + i);
        }
    }
}
