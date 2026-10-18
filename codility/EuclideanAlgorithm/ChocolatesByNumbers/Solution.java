/*
Two positive integers N and M are given. Integer N represents the number of chocolates arranged in a circle, numbered from 0 to N − 1.

You start to eat the chocolates. After eating a chocolate you leave only a wrapper.

You begin with eating chocolate number 0. Then you omit the next M − 1 chocolates or wrappers on the circle, and eat the following one.

More precisely, if you ate chocolate number X, then you will next eat the chocolate with number (X + M) modulo N (remainder of division).

You stop eating when you encounter an empty wrapper.

For example, given integers N = 10 and M = 4. You will eat the following chocolates: 0, 4, 8, 2, 6.

The goal is to count the number of chocolates that you will eat, following the above rules.

Write a function:

class Solution { public int solution(int N, int M); }

that, given two positive integers N and M, returns the number of chocolates that you will eat.

For example, given integers N = 10 and M = 4. the function should return 5, as explained above.

Write an efficient algorithm for the following assumptions:

N and M are integers within the range [1..1,000,000,000].
*/

import java.util.*;
import java.lang.*;
import java.io.*;

class Solution
{
	public static void main(String[] args) {
        Solution solver = new Solution();

        runTest(solver, "Example 1 (Common factor)", 10, 4, 5);
        runTest(solver, "Coprime pair (All chocolates eaten)", 10, 3, 10);
        runTest(solver, "Step equals circle size", 4, 4, 1);
        runTest(solver, "Step size of 1", 7, 1, 7);
        runTest(solver, "Circle size of 1", 1, 10, 1);
        runTest(solver, "Step larger than circle (M > N)", 3, 10, 3);
        runTest(solver, "Circle is a multiple of step", 20, 4, 5);
        runTest(solver, "Large values (Near 1,000,000,000 limit)", 1_000_000_000, 1_000_000_000, 1);
        runTest(solver, "Large coprime values", 1_000_000_000, 999_999_997, 1_000_000_000);
    }

    private static void runTest(Solution solver, String testName, int n, int m, int expected) {
        int actual = solver.solution(n, m);
        boolean passed = (actual == expected);
        System.out.printf("[%s] %s | N=%d, M=%d -> Expected: %d, Got: %d%n",
                passed ? "PASS" : "FAIL", testName, n, m, expected, actual);
    }
    
    public int solution(int N, int M) {
        int gcd = getGcd(N, M);
        return N/gcd;
    }
    
    static int getGcd(int N, int M) {
        if(M == 0) {
            return 1;
        }

        int mod = N % M;

        if( mod == 0){
            return M;
        }

        return getGcd(M, mod);
    }
}
