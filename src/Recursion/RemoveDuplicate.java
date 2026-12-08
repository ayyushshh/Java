package Recursion;

public class RemoveDuplicate {
    public static void duplicate(StringBuilder newStr, String str, int idx, boolean[] map){
        if(idx == str.length()){
            System.out.println(newStr);
            return;
        }
        char currentChar = str.charAt(idx);
        if(map[currentChar-'a']){
            duplicate(newStr, str, idx+1, map);
        }else{
            map[currentChar-'a'] = true;
            duplicate(newStr.append(currentChar), str, idx+1, map);
        }
    }
    public static void main(String[] args) {
        StringBuilder newStr = new StringBuilder("");
        String str = "aappnacoollegee";
        boolean[] map = new boolean[26];
        int idx = 0;
        duplicate(newStr, str, idx, map);
    }
}
