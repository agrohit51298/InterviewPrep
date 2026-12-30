package com.rohit.prep.DSA.problems.arrays;

public class MaxProductSubArray {

    public int maxProduct(int[] nums) {

        int best = Integer.MIN_VALUE;
        int largest = 1;
        int smallest = 1;

        for (int x : nums) {

            int a = largest * x;
            int b = smallest * x;

            largest = Math.max(a, b);
            smallest = Math.min(a, b);
            best = Math.max(best, largest);

            if (largest <= 0) {
                largest = 1;
            }

        }
        return best;
    }

    public static void main(String[] args) {
        MaxProductSubArray mpsa = new MaxProductSubArray();
        int[] nums = {2, 3, -2, 4};
        System.out.println("Maximum product subarray: " + mpsa.maxProduct(nums)); // Output: 6
    }
}
