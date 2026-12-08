package Strings;

public class stringBuilder {
    public static void main(String[] args) {
        //type of stringBuilder is not string
        StringBuilder sb = new StringBuilder("");
        //to convert stringBuilder to string we use this
        sb.toString();//this will convert to the string the only condition is it should be an object
        //one example is we can use it in
        //Integer a = 10;
        //here we can do a.toString(); this is right because it is possible, and it's an object
        //appending letter is String
        for ( char st='a'; st<='z'; st++){//tc is O(26)
            sb.append(st);
        }
        System.out.println(sb);
    }
}
