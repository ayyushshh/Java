package Bits.operations;

public class setIth {
    public static int setith(int num, int i){
        int bitMask = 1 << i;
        return bitMask | num;
    }
    public static void main(String[] args) {
        System.out.println(setith(10, 2));
        System.out.println(setith(15, 3));
    }
}
