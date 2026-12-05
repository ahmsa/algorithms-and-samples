/*
A prime is a positive integer X that has exactly two distinct divisors: 1 and X. The first few prime integers are 2, 3, 5, 7, 11 and 13.

A prime D is called a prime divisor of a positive integer P if there exists a positive integer K such that D * K = P. For example, 2 and 5 are prime divisors of 20.

You are given two positive integers N and M. The goal is to check whether the sets of prime divisors of integers N and M are exactly the same.

For example, given:

N = 15 and M = 75, the prime divisors are the same: {3, 5};
N = 10 and M = 30, the prime divisors aren't the same: {2, 5} is not equal to {2, 3, 5};
N = 9 and M = 5, the prime divisors aren't the same: {3} is not equal to {5}.
Write a function:

class Solution { public int solution(int[] A, int[] B); }

that, given two non-empty arrays A and B of Z integers, returns the number of positions K for which the prime divisors of A[K] and B[K] are exactly the same.

For example, given:

    A[0] = 15   B[0] = 75
    A[1] = 10   B[1] = 30
    A[2] = 3    B[2] = 5
the function should return 1, because only one pair (15, 75) has the same set of prime divisors.

Write an efficient algorithm for the following assumptions:

Z is an integer within the range [1..100,000];
each element of arrays A and B is an integer within the range [1..2,147,483,647].
*/

import java.util.*;

class Solution {
    public static void main(String[] args) {
        Solution sol = new Solution();

        // Test 1: Codility sample case (Expected: 1)
        // Pairs: (15, 75) -> match, (10, 30) -> no, (3, 5) -> no
        runTest(sol, 1,
                new int[]{15, 10, 3},
                new int[]{75, 30, 5},
                1);

        // Test 2: Different powers of the same primes (Expected: 4)
        // Pairs: (12, 18) -> {2,3}, (8, 32) -> {2}, (100, 10) -> {2,5}, (72, 108) -> {2,3}
        runTest(sol, 2,
                new int[]{12, 8, 100, 72},
                new int[]{18, 32, 10, 108},
                4);

        // Test 3: Edge cases involving 1 and identical numbers (Expected: 3)
        // Pairs: (1, 1) -> empty set matches empty set, (1, 2) -> no, (7, 1) -> no, (17, 17) -> match, (100, 100) -> match
        runTest(sol, 3,
                new int[]{1, 1, 7, 17, 100},
                new int[]{1, 2, 1, 17, 100},
                3);

        // Test 4: High exponent imbalance requiring multiple GCD steps (Expected: 2)
        // 2^30 = 1,073,741,824 vs 2^1 = 2 -> both {2}
        // 3^19 = 1,162,261,467 vs 3^2 = 9 -> both {3}
        // 2^29 * 3 = 1,610,612,736 vs 2^20 = 1,048,576 -> {2,3} vs {2} (no)
        runTest(sol, 4,
                new int[]{1073741824, 1162261467, 1610612736},
                new int[]{2, 9, 1048576},
                2);

        // Test 5: Large prime numbers near Integer.MAX_VALUE (Expected: 1)
        // 2,147,483,647 (Mersenne prime M31)
        // 2,147,483,629 (Prime)
        runTest(sol, 5,
                new int[]{2147483647, 2147483647, 2147483646},
                new int[]{2147483647, 2147483629, 2147483647},
                1);

        // Test 6: All mismatches (Expected: 0)
        // Coprime pairs and subsets where one has an extra prime factor
        runTest(sol, 6,
                new int[]{2, 6, 14, 30},
                new int[]{3, 15, 21, 42},
                0);

        // Test 7: Failing case exposing premature termination on x == iGcd (Expected: 0)
        // 6 = 2 * 3, 2 = 2 -> {2, 3} vs {2} (no)
        // On first call (x = 6, iGcd = 2): aDiv = 3, innerGcd = gcd(3, 2) = 1 -> returns false
        // With (12, 2): 12 = 2^2 * 3, 2 = 2 -> {2, 3} vs {2} (no)
        // On first call (x = 12, iGcd = 2): aDiv = 6, innerGcd = gcd(6, 2) = 2 -> recurses with (2, 2) -> hits x == iGcd and falsely returns true!
        runTest(sol, 7,
                new int[]{12},
                new int[]{2},
                0);

        // Test 8: Failing case exposing premature termination on x == iGcd (Expected: 0)
        // 6 = 2 * 3, 2 = 2 -> {2, 3} vs {2} (no)
        // On first call (x = 6, iGcd = 2): aDiv = 3, innerGcd = gcd(3, 2) = 1 -> returns false
        // With (12, 2): 12 = 2^2 * 3, 2 = 2 -> {2, 3} vs {2} (no)
        // On first call (x = 12, iGcd = 2): aDiv = 6, innerGcd = gcd(6, 2) = 2 -> recurses with (2, 2) -> hits x == iGcd and falsely returns true!
        runTest(sol, 8,
                new int[]{15},
                new int[]{75},
                1);
    }

    private static void runTest(Solution sol, int testId, int[] A, int[] B, int expected) {
        int actual = sol.solution(A, B);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.printf("Test %d [%s]: Expected = %d, Got = %d | A=%s, B=%s%n",
                testId, status, expected, actual, Arrays.toString(A), Arrays.toString(B));
    }

    public int solution(int[] A, int[] B) {
        try {
            int matchCntr = 0;
            for(int i = 0; i < A.length; i++){
                if(doTheySharePrimes(A[i], B[i])){
                    matchCntr++;
                }
            }
            return matchCntr;
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            return -1;
        }
    }

    boolean doTheySharePrimes(int a, int b){
        if(a == b){
            return true;
        }

        if(a == 0 || b == 0){
            return false;
        }

        int gcd = getGcd(a, b);

        if(gcd == 1){
            return false;
        }

        int aDiv = a / gcd;

        while(aDiv > 1){
            int aGcd = getGcd(aDiv, gcd);
            if(aGcd == 1){
                return  false;
            }
            aDiv = aDiv / aGcd;
        }

        aDiv = b / gcd;

        while(aDiv > 1){
            int aGcd = getGcd(aDiv, gcd);
            if(aGcd == 1){
                return  false;
            }
            aDiv = aDiv / aGcd;
        }

        return true;
    }

    int getGcd(int a, int b){
        if(b == 0){
            return Math.abs(a);
        }

        return getGcd(b, a % b);
    }
}