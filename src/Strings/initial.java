package Strings;

import java.util.Scanner;

public class initial {
    public static void main(String[] args) {
        //string are immutable = you cannot modify string while using loop or anything if you want you have to create new string
        Scanner sc = new Scanner(System.in);
//        char[] arr = {'a', 'b', 'c'};
        String str = "abc";
//        String str1 = new String("abfse"); //it is not used
//        String name = sc.next();
//        String newName = sc.nextLine();
        //concatenation
//        System.out.println(newName + name);
//        System.out.println(newName.length());// in array length it is a property but in string length is a function
        //charAt
//        System.out.println(str.charAt(0));
//        System.out.println(str.length());
//        for(int i=0; i<str.length(); i++){
//            System.out.print(str.charAt(i) + " ");
//        }
        //comparing method
        String s = "abc";
        String n = new String("abc");
        System.out.println(s.equals(n));//this is for the comparison of string
        System.out.println(("a".compareToIgnoreCase("b")));//this is for lexographical comparison

//        String s1 = "123";
//int num1 = Integer.parseInt(s1);   // converts to int
//
//String s2 = "45.67";
//double num2 = Double.parseDouble(s2); // converts to double

//        int num = 123;
//        String str = String.valueOf(num);  // "123"
//        orr
//int num = 456;
//String str = Integer.toString(num);  // "456"
        //int num = 789;
        //String str = num + "";  // "789"
    }
}
