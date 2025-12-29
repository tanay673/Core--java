public class ArmstrongNumber {

    public static boolean isArmstrong(int num){
        int tempNum = num;
        int tempNum2 = num;
        int count = 0;
        while (tempNum > 0) {
            count++;
            tempNum/=10;
        }

        int sum=0;
        while (tempNum2 > 0) {
            int digit = tempNum2%10;
            sum+= Math.pow(digit, count);
            tempNum2/=10;
        }

        if(sum == num){
            return true;
        }
        return false;
    }
    public static void main(String[] args) {
        System.out.println(isArmstrong(153));
    }
}
