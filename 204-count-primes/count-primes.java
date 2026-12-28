class Solution {
    public int countPrimes(int n) {
   
        // consider elements are prime i.e. by deafult false means prime;
        boolean[] isNotPrime = new boolean[n]; // by default false 
        int count = 0;
        
        for (int i = 2; i * i < n; i++) {
            if (!isNotPrime[i]) {  //if i is false then true all of its multiple
              
                for (int j = i * i; j < n; j += i) {
                    isNotPrime[j] = true;
                }
            }
        }


        for (int i = 2; i < n; i++) {
            if (!isNotPrime[i]) {
                count++;
            }
        }

        return count;
    }
}
