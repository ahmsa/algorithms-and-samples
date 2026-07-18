/*
A prime is a positive integer X that has exactly two distinct divisors: 1 and X. The first few prime integers are 2, 3, 5, 7, 11 and 13.

A semiprime is a natural number that is the product of two (not necessarily distinct) prime numbers. The first few semiprimes are 4, 6, 9, 10, 14, 15, 21, 22, 25, 26.

You are given two non-empty arrays P and Q, each consisting of M integers. These arrays represent queries about the number of semiprimes within specified ranges.

Query K requires you to find the number of semiprimes within the range (P[K], Q[K]), where 1 ≤ P[K] ≤ Q[K] ≤ N.

For example, consider an integer N = 26 and arrays P, Q such that:

    P[0] = 1    Q[0] = 26
    P[1] = 4    Q[1] = 10
    P[2] = 16   Q[2] = 20
The number of semiprimes within each of these ranges is as follows:

(1, 26) is 10,
(4, 10) is 4,
(16, 20) is 0.
Write a function:

class Solution { public int[] solution(int N, int[] P, int[] Q); }

that, given an integer N and two non-empty arrays P and Q consisting of M integers, returns an array consisting of M elements specifying the consecutive answers to all the queries.

For example, given an integer N = 26 and arrays P, Q such that:

    P[0] = 1    Q[0] = 26
    P[1] = 4    Q[1] = 10
    P[2] = 16   Q[2] = 20
the function should return the values [10, 4, 0], as explained above.

Write an efficient algorithm for the following assumptions:

N is an integer within the range [1..50,000];
M is an integer within the range [1..30,000];
each element of arrays P and Q is an integer within the range [1..N];
P[i] ≤ Q[i].
*/
import java.util.Arrays;
import java.util.*;

public class Solution {
    
    public int[] solution(int N, int[] P, int[] Q) {
        List<Integer> primes = getPrimes(N);
        log("primes: " + toString(primes));
        boolean[] semiPrimes = getSemiPrimes(primes, N);
        log("semiPrimes: " + toString(semiPrimes));
        int[] semiPrimeTally = getSemiPrimeTally(N, semiPrimes);
        log("semiPrimeTally: " + toString(semiPrimeTally));
        int[] allSemiPrimes = getAllSemiPrimes(semiPrimeTally, P, Q);
        log("allSemiPrimes: " + toString(allSemiPrimes));
        return allSemiPrimes;
    }

    List<Integer> getPrimes(int N){
        List<Integer> primes = new ArrayList<Integer>();

        primes.add(1);

        int sqrRt = (int)Math.sqrt(N) + 2;

        boolean[] isPrime = new boolean[N + 1];
        Arrays.fill(isPrime, true);

        for(int i = 2; i < isPrime.length; i++){
            if(isPrime[i]){
                primes.add(i);
                for(int j = i + i; j <= isPrime.length; j = j + i){
                    if(j >= isPrime.length){
                        continue;
                    }
                    isPrime[j] = false;
                }
            }
        }

        return primes;
    }

    boolean[] getSemiPrimes(List<Integer> primes, int N){
        boolean[] semiPrimes = new boolean[N + 1];
        Arrays.fill(semiPrimes, false);    
        for(int i = 1; i < primes.size(); i++){
            for(int j = i; j < primes.size(); j++){
                int y = primes.get(i) * primes.get(j);
                if(y >= semiPrimes.length){
                    break;
                }
                semiPrimes[y] = true;
            }
        }
        return semiPrimes;
    }

    int[] getSemiPrimeTally(int N, boolean[] semiPrimes){
        int[] semiPrimeTally = new int[semiPrimes.length];
        Arrays.fill(semiPrimeTally, 0);
        for(int i = 4; i < semiPrimes.length; i++){
            if(semiPrimes[i]){
                semiPrimeTally[i] = semiPrimeTally[i - 1] + 1;
            } else {
                semiPrimeTally[i] = semiPrimeTally[i - 1];
            }
        }
        return semiPrimeTally;
    }

    int[] getAllSemiPrimes(int[] semiPrimeTally, int[] P, int[] Q){
        int[] allSemiPrimes = new int[P.length];

        for(int i = 0; i < P.length; i++){
            int strt = P[i];
            if(strt > 0){
                strt--;
            }
            
            int end = Q[i];
            int semiPrimeCntr = semiPrimeTally[end] - semiPrimeTally[strt];
            allSemiPrimes[i] = semiPrimeCntr;
        }

        return allSemiPrimes;
    }

    void log(String str){
        System.out.println(str);
    }

    String toString(int[] nums){
        StringBuilder sb = new StringBuilder();

        for(int i = 0; i < nums.length; i++){
            if(i > 0){
                sb.append(", ");
            }
            sb.append("[" + i + "]: ");
            sb.append(nums[i]);
        }

        return sb.toString();
    }

    String toString(List<Integer> nums){
        StringBuilder sb = new StringBuilder();

        for(int i = 0; i < nums.size(); i++){
            if(i > 0){
                sb.append(", ");
            }
            sb.append("[" + i + "]: ");
            sb.append(nums.get(i));
        }

        return sb.toString();
    }

    String toString(boolean[] bools){
        StringBuilder sb = new StringBuilder();

        for(int i = 0; i < bools.length; i++){
            if(i > 0){
                sb.append(", ");
            }
            sb.append("[" + i + "]: ");
            sb.append(bools[i]);
        }

        return sb.toString();
    }

    public static void main(String[] args) {
        Solution solver = new Solution();
        boolean allPassed = true;

        System.out.println("Running Semiprime Count Query Tests...\n");

        // --- Test Case 1: Codility Example ---
        int N1 = 26;
        int[] P1 = {1, 4, 16};
        int[] Q1 = {26, 10, 20};
        int[] expected1 = {10, 4, 0};
        allPassed &= verify("Test 1 (Example Case)", solver.solution(N1, P1, Q1), expected1);

        // --- Test Case 2: Minimal Inputs (Edge Cases) ---
        // Semiprimes start at 4 (2 * 2). Range [1, 3] should have 0.
        int N2 = 5;
        int[] P2 = {1, 4, 4};
        int[] Q2 = {3, 4, 5}; 
        int[] expected2 = {0, 1, 1}; // 4 is semiprime, 5 is prime
        allPassed &= verify("Test 2 (Small Ranges & Edge Cases)", solver.solution(N2, P2, Q2), expected2);

        // --- Test Case 3: Identical Single-Element Ranges ---
        int N3 = 10;
        int[] P3 = {4, 5, 6, 9, 10};
        int[] Q3 = {4, 5, 6, 9, 10};
        int[] expected3 = {1, 0, 1, 1, 1}; // 4(2x2), 6(2x3), 9(3x3), 10(2x5) are semiprimes. 5 is prime.
        allPassed &= verify("Test 3 (Single Element Ranges)", solver.solution(N3, P3, Q3), expected3);

        // --- Test Case 4: Complete Range with Perfect Square Primes ---
        // Semiprimes up to 15: 4, 6, 9, 10, 14, 15 (Total 6)
        int N4 = 15;
        int[] P4 = {1};
        int[] Q4 = {15};
        int[] expected4 = {6};
        allPassed &= verify("Test 4 (Full Range Boundary)", solver.solution(N4, P4, Q4), expected4);

        // --- Test Case 5: Large Performance Load Simulation ---
        // Simulating maximum constraints: N = 50,000, M = 30,000 queries
        int N5 = 50000;
        int M5 = 30000;
        int[] P5 = new int[M5];
        int[] Q5 = new int[M5];
        
        // Fill queries with varying ranges
        for (int i = 0; i < M5; i++) {
            P5[i] = (i % 100) + 1;
            Q5[i] = N5 - (i % 100);
        }

        System.out.print("Test 5 (Performance - Max Constraints): ");
        long startTime = System.currentTimeMillis();
        int[] result5 = solver.solution(N5, P5, Q5);
        long endTime = System.currentTimeMillis();
        
        if (result5 != null && result5.length == M5) {
            System.out.println("PASSED (Executed in " + (endTime - startTime) + " ms)");
        } else {
            System.out.println("FAILED (Invalid output size)");
            allPassed = false;
        }

        // --- Final Verdict ---
        System.out.println("\n------------------------------------");
        if (allPassed) {
            System.out.println("All basic structure checks passed! barakah Allah feek.");
        } else {
            System.out.println("Some tests failed. Check your logic alignment.");
        }
    }

    private static boolean verify(String testName, int[] actual, int[] expected) {
        if (Arrays.equals(actual, expected)) {
            System.out.println(testName + ": PASSED");
            return true;
        } else {
            System.out.println(testName + ": FAILED");
            System.out.println("   Expected: " + Arrays.toString(expected));
            System.out.println("   Actual:   " + Arrays.toString(actual));
            return false;
        }
    }
}
