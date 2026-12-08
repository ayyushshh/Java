package Recursion;

public class FriendsPairingProblem {
    public static int pairs(int n){
        if(n==1 || n==2){
            return n;
        }
//        int o1 = pairs(n-1);
//        int fw2 = pairs(n-2);
//        int pairsWays = (n-1)*fw2;
//        int total = o1 + pairsWays;
        return pairs(n-1) + (n-1) * pairs(n-2);
    }
    public static void main(String[] args) {
        pairs(3);
    }
}
