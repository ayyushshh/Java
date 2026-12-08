package Strings;
//tc is O(n*x(x is total number of letters in string means compareTo check every letter))
//this is lexographically check here length is not check if the letter start with only higher alphabet that will be the result
public class largestString {
    public static void main(String[] args) {
        String[] str = {"mango", "apple", "banana", "z"};//here the largest will be z
        String largest = str[0];
        String large = "afsuebgjks";

        for (int i=1; i<str.length; i++){
            if(largest.compareToIgnoreCase(str[i]) < 0){
                largest = str[i];
            }
        }
        System.out.println(largest);
    }
}
