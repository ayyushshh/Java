public class gcd {
    public static void main(String[] args) {
        // gcd(hcf) of gcd(a, b) = gcd(b, a%b)
        int num1 = 12;
        int num2 = 18;
        while(num2!=0){
            int temp = num2;
            num2 = num1%num2;
            num1 = temp;
        }
        System.out.println(num1);
    }
}
