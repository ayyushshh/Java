package Bits;

public class initial {
    //bits are of two - 0,1
    public static void main(String[] args) {
        //Binary and &
        System.out.println(7 & 6);
        //binary or  |
        System.out.println(6 | 7);
        //binary xor ^
        System.out.println(7 ^ 3);
        //binary 1's compliment ~
        System.out.println(~7);
        System.out.println(~0);
        //binary left shift
        System.out.println(65 << 10);
        //binary right shift
        System.out.println(8 >> 3);
        //one way to find num to binary form
        System.out.println(Integer.toBinaryString(15));
        //if you are passing binary as a input add 0b at the msb side like ex : 0b010001101010
    }
}
