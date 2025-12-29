public class PalindromeNumber {
    static boolean isPalindrome(int num){
        int tempNum = num;
        int reverse = 0;
        
        while (tempNum >0) {
            int digit = tempNum%10;
            reverse = reverse*10 + digit;
            tempNum/=10;
            
        }

        if (reverse == num) {
            return true;
        }
        return false;
    }
    public static void main(String[] args) {
        System.out.println(isPalindrome(1221));
    }
}
