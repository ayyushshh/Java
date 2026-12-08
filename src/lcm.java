public class lcm {
    public static void main(String[] args) {
        // formula for finding lcm = (num1 * num2)/ gcd(hcf)
        int num1 = 12;
        int num2 = 18;
        int newNum = num1*num2;
        while(num2 != 0){
            int temp = num2;
            num2 = num1%num2;
            num1 = temp;
        }
        System.out.println(newNum/num1);
    }
}
