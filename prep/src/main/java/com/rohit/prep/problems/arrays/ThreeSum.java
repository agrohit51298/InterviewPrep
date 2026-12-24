package com.rohit.prep.problems.arrays;

import java.util.*;

public class ThreeSum {

    //Brute Force Approach
    public List<List<Integer>> threeSum(int[] nums) {

        Set<List<Integer>> result = new HashSet<>();
        int high, mid;
        Arrays.sort(nums);

        for (int i = 0; i < nums.length - 2; i++) {
            mid = i + 1;
            high = nums.length - 1;
            while (mid < high) {
                if (nums[i] + nums[high] + nums[mid] < 0) {
                    mid++;
                } else if (nums[i] + nums[high] + nums[mid] > 0) {
                    high--;
                } else {
                    result.add(List.of(nums[i], nums[mid], nums[high]));
                    high--;
                    mid++;
                }
            }
        }
        return new ArrayList<>(result);
    }

    //Optimized Approach
    public List<List<Integer>> threeSum1(int[] nums) {

        List<List<Integer>> result = new ArrayList<>();
        int high, mid;
        Arrays.sort(nums);

        for (int i = 0; i < nums.length - 2; i++) {
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }
            if (nums[i] > 0) {
                break;
            }
            mid = i + 1;
            high = nums.length - 1;
            while (mid < high) {
                if (nums[i] + nums[high] + nums[mid] < 0) {
                    mid++;
                } else if (nums[i] + nums[high] + nums[mid] > 0) {
                    high--;
                } else {
                    result.add(List.of(nums[i], nums[mid], nums[high]));
                    high--;
                    mid++;
                    while (mid < high && (nums[mid] == nums[mid - 1])) {
                        mid++;
                    }
                }
            }
        }
        return result;
    }

    public static void main(String[] args) {
        ThreeSum ts = new ThreeSum();
        int[] nums = {-1, 0, 1, 2, -1, -4};
        List<List<Integer>> result = ts.threeSum1(nums);
        System.out.println("Triplets: " + result); // Output: Triplets: [[-1, -1, 2], [-1, 0, 1]]
    }

}
