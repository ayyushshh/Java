package Bits.operations;

public class clearLastInterval {
    public static int result(int num, int index){
        //first approach
//        int prevBitMask = num>>index;
//        int bitMask = prevBitMask << index;
//        return bitMask;
        //second approach // -1 == ~0
        int bitMask = ((-1) << index); // or we can write it as (~0 << index); both does the same thing
        return num & bitMask;
    }
    public static void main(String[] args) {
        System.out.println(result(15, 2));
    }
}
