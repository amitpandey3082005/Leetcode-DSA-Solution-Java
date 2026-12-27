class Solution {
    public int smallestValue(int n) {
        while (true) {
            int sum = getPrimeFactorSum(n);
            
            // if sum is equal to n then return n (e.g 4 = 2*2 so on adding 2+2 it will be exactly same)
            if (sum == n) {
                return n;
            }
            
            n = sum; // update n with sum 
        }
    }
    // method for sum of prime factor 
    private int getPrimeFactorSum(int num) {
        int sum = 0;
        
        for (int i = 2; i * i <= num; i++) {
            while (num % i == 0) {
                sum += i;
                num /= i; // update number n by dividing the by i 
            }
        }
        
        // if number is greater than 1 i.e it is already a prime number 
        if (num > 1) {
            sum += num;
        }
        
        return sum;
    }
}
