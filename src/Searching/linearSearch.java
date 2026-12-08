package Searching;
//here time complexity is O(n)

public class linearSearch {
    public static int Search(int[] num, int findNum){
        for(int i=0; i<num.length; i++ ){
            if(num[i] == findNum){
                return i;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        int[] num = {23, 56, 10, 34, 1, 2, 6, 9, 0};
        int findNum = 9;

        int find = Search(num, findNum);
        if(find == -1){
            System.out.println("number not found");
        }else{
            System.out.println("number found : at index " + find);
        }
    }
}
