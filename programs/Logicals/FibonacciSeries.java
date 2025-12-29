public class FibonacciSeries {
    public static void main(String[] args) {
        int firstNum = 0;
        int secondNum = 1;
        
        System.out.println(firstNum);
        System.out.println(secondNum);

        for (int i = 0; i < 10; i++) {
           int thirdNum = firstNum + secondNum;
           System.out.println(thirdNum);
           firstNum = secondNum;
           secondNum = thirdNum;
        }
    }
}
