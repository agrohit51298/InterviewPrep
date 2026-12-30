package com.rohit.prep.DSA.problems.arrays;

import java.util.HashSet;
import java.util.Set;

public class LongestConsecutiveSeq {

    public int longestConsecutive(int[] nums) {
        int maxLength=0;
        Set<Integer> set = new HashSet<>();
        for(int n:nums){
            set.add(n);
        }

        int i=0;
        for(int num:set){
            int length=1;
            int next=num+1;
            if (!set.contains(num - 1)) {
                while(set.contains(next)) {
                    length++;
                    next++;
                }
            }
            maxLength=Math.max(maxLength,length);
        }
        return maxLength;
    }

    public static void main(String[] args) {
        LongestConsecutiveSeq lcs = new LongestConsecutiveSeq();
        int[] nums = {100, 4, 200, 1, 3, 2};
        System.out.println("Longest consecutive sequence length: " + lcs.longestConsecutive(nums)); // Output: 4
    }

}
