package Strings;
//check if the string is palindrome or not
public class palindrome {
    public static void main(String[] args) {
        String str = "razor";
        int start = 0;
        int end = str.length()-1;
        for (int i=0; i<str.length()/2; i++){
            if(str.charAt(start) != str.charAt(end)){
                System.out.println("not a palindrome");
                return;
            }
            start++;
            end--;
        }
        System.out.println("the given string is palindrome");
    }
}
