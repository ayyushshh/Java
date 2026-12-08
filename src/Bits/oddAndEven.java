package Bits;

public class oddAndEven {
    public static void find(int num){
        int bitMask = 1;
        if((num & bitMask) == 0){
            System.out.println("number is even");
        }else {
            System.out.println("number is odd");
        }
    }
    public static void main(String[] args) {
        //finding odd and even using bits
        find(13);
        find(12);
        find(69);
    }
}
