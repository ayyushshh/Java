package Bits.operations;

public class updateIth {
    public static int update(int num, int index, int bit){
        if(bit == 1){
            //then we will do set -- we do 0 -> 1
            int bitMask = 1 << index;
            return bitMask | num;
        }else if(bit == 0){
            //then we will clear the bit to zero
            int bitMask = ~(1<<index);
            return bitMask & num;
        }else{
            System.out.println("wrong input");
            return 0;
        }
    }
    public static int clear(int num, int index){
        int bitMask = ~(1<<index);
        return bitMask & num;
    }
    public static int updateSecond(int num, int index, int bit){
        int n = clear(num, index);
        int bitMask = bit<<index;
        return bitMask | n;
    }

    public static void main(String[] args) {
        System.out.println(update(14, 2, 0));
    }
}
