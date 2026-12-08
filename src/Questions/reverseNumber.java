package Questions;

public class reverseNumber {
    public static void main(String[] args) {
        int num = 134525;
        int rev = 0;
//        while(num > 0){
//            int lastDigit = num % 10;
//            System.out.print(lastDigit);
//            num = num /10;
//        }
//        System.out.println();
        while(num>0){
            int lastNum = num % 10;
            rev = (rev * 10) + lastNum;
//            System.out.print(rev);
            num = num / 10;
        }
        System.out.println(rev);
    }
}
