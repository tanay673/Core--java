public class ReverseANumber {
    public static int reverse(int i){
        int reverse=0;
        
        while (i>0) {
            int digit = i%10;
            reverse = reverse * 10 + digit;
            i/=10;
        }
        return reverse;
    }
    public static void main(String[] args) {
     System.out.println(reverse(500));   
    }
}
