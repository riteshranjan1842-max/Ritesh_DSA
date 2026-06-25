package MathAndNumberTheory;

public class SieveOfEratosthenes {
    static void main() {
        int n = 1000;
        int[] prime = new int[n+1];
//        for(int i = 2; i <= n; i++){
//            prime[i] = 1;
//        }
        for(int i = 2; i*i <= n; i++){
            if(prime[i] == 0){
                for(int j = i*i; j<=n; j+=i){
                    prime[j] = 1;
                }
            }
        }
        int count = 0;
       for(int i = 2; i <= n; i++){
           if(prime[i] == 0){
               System.out.print(i + " ");
               count++;
           }
           if(count == 10){
               System.out.println();
               count = 0;
           }
       }

    }
    public static boolean isPrime(int n){
        for(int i = 2; i*i <= n; i++){
            if(n%i==0){
                return false;
            }
        }
        return true;
    }

}
