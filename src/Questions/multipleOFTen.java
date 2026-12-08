//use of break statement
package Questions;

import java.util.Scanner;

public class multipleOFTen {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        do{
            int num = sc.nextInt();
            if(num % 10 == 0){
                System.out.println("multiple of ten come");
                break;
            }
            System.out.println(num);
        }while(true);
    }
}
