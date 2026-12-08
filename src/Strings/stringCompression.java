package Strings;

public class stringCompression {//tc will be O(n)
    public static void main(String[] args) {
        StringBuilder str = new StringBuilder("aaabbbbccddgnjsjj");
        StringBuilder ne = new StringBuilder();

        int count = 1;
        for (int i = 0; i < str.length() - 1; i++) {
            if (str.charAt(i) == str.charAt(i + 1)) {
                count++;
            } else {
                ne.append(str.charAt(i));
                if (count > 1) {
                    ne.append(count);
                }
                count = 1; // reset
            }
        }

        // handle the last character group
        ne.append(str.charAt(str.length() - 1));
        if (count > 1) {
            ne.append(count);
        }

        System.out.println(ne.toString());
    }
}
