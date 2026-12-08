package Bits.operations;
//one approach to solve this problem
public class getIth {
    public static void getith(int num, int index){
//        int bitMask = 1;
        //another approach
        int bitMask = 1 << index;
        if((bitMask & num) == 0){
            System.out.println("the index digit is 0");
        }else{
            System.out.println("the index is 1");
        }
//        if(((num >> index) & bitMask) == 0){
//            System.out.println("the index digit is 0");
//        }else{
//            System.out.println("the index is 1");
//        }
    }
    public static void main(String[] args) {
        getith(13, 3);
        getith(65, 5);
        System.out.println(Integer.toBinaryString(65));
    }
}
