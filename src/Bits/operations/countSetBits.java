package Bits.operations;

public class countSetBits {
    public static void main(String[] args) {
        int num = 15, count = 0;
        while(num > 0){
            if((num & 1) != 0){
                count++;
            }
            num = num>>1;
        }
        System.out.println(count);
    }
}
