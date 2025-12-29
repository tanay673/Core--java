public class PrimeNumber {

    public static void prime(int upto){
        for (int i = 2; i <= upto; i++) {
            boolean isPrime = true;
            for (int j = 2; j*j <= i; j++) {
                if(i%j==0){
                    isPrime=false;
                    break;
                }
            }
            if (isPrime) {
               System.out.println(i); 
            }
        }
    }

    public static boolean isPrime(int n){
        for (int i = 2; i*i <= n; i++) {
                if(n%i == 0){
                    return false;
                }
        }
        return true;
    }

    public static void firstNPrimes(int n){
        int count = 0;
        int i = 2;
      while (count <= n) {
        if(isPrime(i)){
            System.out.println(i);
            count++;
        }
        i++;
      }
    }

    public static void main(String[] args) {
        // prime(100);
        firstNPrimes(10);
    }
}