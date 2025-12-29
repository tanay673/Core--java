// A strong number is a number whose sum of the factorials of its individual digits is equal to the original number.
// Examples:
// 1: 1!=1
// 2: 2!=2
// 145: 1!+4!+5!=1+(4×3×2×1)+(5×4×3×2×1)=1+24+120=145

public class StrongNumber {
    public static int factorial(int digit){
        int result = 1;
        for (int i = 1; i<= digit; i++) {
            result*=i;
        }
        return result;
    }

    public static  boolean isStrong(int num){
        int temp = num;
        int sum= 0;
        
        while (temp>0) {
            int digit = temp%10;
            sum += factorial(digit);
            temp/=10;
        }

        if (sum == num) {
            return true;
        }
        return false;
    }
    public static void main(String[] args) {
        System.out.println(isStrong(145));
        
        
        
    }
}
