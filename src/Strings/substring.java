package Strings;

public class substring {
    public static void main(String[] args) {
        String str = "HelloWorld";
        int s = 0;
        int e = 5;
        //it will print up-to 1 number before
//        String newStr = "";
//        for (int i=s;i<e; i++){
//            newStr += str.charAt(i);
//        }
//        System.out.println(newStr);
//        the alternate way to print subString
        System.out.println(str.substring(0,5));
    }
}
