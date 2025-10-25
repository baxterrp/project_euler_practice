package io.baxter.project_euler.solutions;

/*
    Problem 1:
    If we list all the natural numbers below 10 that are multiples of 3 or 5, we get 3, 5, 6, and 9.
    The sum of these multiples is 23. Find the sum of all the multiples of 3 or 5 below 1000
*/
public class MultiplesOfThreeAndFive {
    public static long run(long target){
        return
                // all numbers under target % 3 +
                calculate(3, target) +

                // all numbers under target % 5 -
                calculate(5, target) -

                // all numbers under target % 15 (since we already added them)
                calculate(15, target);
    }

    private static long calculate(long divisor, long target){
        // 3 + 6 + 9 + .... 999 = 3*(1 + 2 + 3 ... 333)
        // 333 = 999 / 3
        // 3 + 6 + 9 ...999 = (333 * (333 + 1)) / 2
        long ceiling = target / divisor;
        return divisor * (ceiling * (ceiling + 1)) / 2;
    }
}
