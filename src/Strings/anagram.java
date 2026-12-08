package Strings;

import java.util.Scanner;

public class anagram {
    public static void Ana(String m, String n){
        if(m.length() != n.length()) return;
        int count = 0;
        for(int i=0; i<m.length()-1; i++){
            for (int j=0; j<n.length()-1; j++){
                if(m.charAt(i) == n.charAt(j)){
                    count++;
                }
            }
        }
        if(count != m.length()-1){
            return;
        }
        System.out.println("both string are anagram");
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str1 = sc.next();
        String str2 = sc.next();
        Ana(str1, str2);
    }
}
