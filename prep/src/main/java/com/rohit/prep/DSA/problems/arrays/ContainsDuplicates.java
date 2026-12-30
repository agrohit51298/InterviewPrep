package com.rohit.prep.DSA.problems.arrays;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class ContainsDuplicates {

    public boolean hasDuplicate(int[] nums) {
        Set<Integer> seen = new HashSet<>();
        for(int a:nums){
            if(!seen.add(a)){
                return true;
            }
        }
        return false;
    }

    public boolean hasDuplicate1(int[] nums) {
        Arrays.sort(nums);
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] == nums[i - 1]) return true;
        }
        return false;
    }

    public static void main(String[] args) {
        ContainsDuplicates cd = new ContainsDuplicates();
        int[] nums = {1,2,3,4,5,1};
        System.out.println(cd.hasDuplicate(nums)); // Output: true
        System.out.println(cd.hasDuplicate1(nums)); // Output: true
    }

}
