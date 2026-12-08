public class functionOverloading {
    //for sum is for function overloading using parameters
    //for subtract this is for function overloading using data types
    public static int sum(int a, int b){
        return a + b;
    }
    public static int sum(int a, int b, int c){
        return a + b + c;
    }
    public static int subtract(int a, int b){
        return a-b;
    }
    public static float subtract(float a, float b){
        return a-b;
    }
    public static void main(String[] args) {
        System.out.println(sum(1,7));
        System.out.println(sum(1,5,9));
        System.out.println(subtract(5,4));
        System.out.println(subtract(95f,47f));
    }
}
