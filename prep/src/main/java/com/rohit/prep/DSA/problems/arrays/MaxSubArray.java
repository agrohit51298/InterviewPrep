package com.rohit.prep.DSA.problems.arrays;

import java.util.Arrays;

public class MaxSubArray {

    public int maxSubArray(int[] nums) {
        int best = Integer.MIN_VALUE;
        int current = 0;
        for(int x:nums){
            if( current < 0 ) current = 0; //drop the negation and start fresh
            current += x; //add the current element to the current sum
            best = Math.max(best,current);
        }
        return best;
    }

    public int[] maxSubArrayWithIndices(int[] nums) {
        int best = Integer.MIN_VALUE;
        int current = 0;
        int start = 0;
        int end = 0;
        int tempStart = 0;

        for (int i = 0; i < nums.length; i++) {
            if (current < 0) {
                current = 0;
                tempStart = i; // potential new start index
            }
            current += nums[i];

            if (current > best) {
                best = current;
                start = tempStart; // update start index
                end = i; // update end index
            }
        }

        return Arrays.copyOfRange(nums, start, end + 1);
    }

    public static void main(String[] args) {

        int[] nums = {5,4,-1,7,8};
        System.out.println(Arrays.toString(Arrays.copyOfRange(nums, 0, 5)));
        MaxSubArray msa = new MaxSubArray();
        System.out.println("Maximum subarray sum: " + msa.maxSubArray(nums));
        int[] result = msa.maxSubArrayWithIndices(nums);
        System.out.println("Maximum subarray sum with indices: " + Arrays.toString(result));
    }
}
