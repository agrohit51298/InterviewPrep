package com.rohit.prep.DSA.problems.arrays;

import java.util.HashMap;
import java.util.Map;

public class TwoSum {

    public int[] twoSum(int[] nums, int target) {
        Map<Integer,Integer> map = new HashMap<>();

        for(int i=0; i<nums.length; i++){
            int need = target - nums[i];
            if(map.containsKey(need)){
                int[] result = {map.get(need),i};
                return result;
            }
            map.put(nums[i],i);
        }
        return new int[2];
    }

    public static void main(String[] args) {
        TwoSum ts = new TwoSum();
        int[] nums = {2, 7, 11, 15};
        int target = 9;
        int[] result = ts.twoSum(nums, target);
        System.out.println("Indices: " + result[0] + ", " + result[1]); // Output: Indices: 0, 1
    }

//    Given an array of integers numbers that is sorted in non-decreasing order.
//    Return the indices (1-indexed) of two numbers, [index1, index2],
//    such that they add up to a given target number target and index1 < index2.
//    Note that index1 and index2 cannot be equal, therefore you may not use the same element twice.
    public int[] twoSum1(int[] numbers, int target) {

        int left = 0;
        int right = numbers.length-1;

        while(left<right){
            int sum = numbers[left]+numbers[right];
            if(sum < target) {
                left++;
            } else if(sum > target){
                right--;
            } else {
                return new int[]{left + 1, right + 1};
            }
        }
        return new int[0];
    }

}
