package Bits.operations;

public class clearIth {
    public static int clearith(int num, int index){
        int bitMask = ~(1 << index);
        return bitMask & num;
    }
    public static void main(String[] args) {
        System.out.println(clearith(10, 1));
        System.out.println(clearith(18, 3));
    }
}
