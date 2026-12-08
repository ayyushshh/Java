package Bits.operations;

public class clearRangeInterval {
    public static int interval(int num, int sRange, int eRange ){
        int starting = (~0 << (eRange + 1));
        int ending = (1<<sRange)-1;
        int bitMask = starting | ending;
        return num & bitMask;
    }
    public static void main(String[] args) {
        System.out.println(interval(10, 2, 4));
    }
}
