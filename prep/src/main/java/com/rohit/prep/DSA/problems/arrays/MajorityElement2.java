package com.rohit.prep.DSA.problems.arrays;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MajorityElement2 {

    //My approach
    public List<Integer> majorityElement(int[] nums) {
        List<Integer> result = new ArrayList<>();
        Map<Integer,Integer> map = new HashMap<>();//element and count
        for(int n:nums){
            map.merge(n,1,Integer::sum);
        }
        for(Map.Entry<Integer,Integer>e:map.entrySet()){
            if(e.getValue()>(nums.length/3)){
                result.add(e.getKey());
            }
        }
        return result;
    }

    //optimizing for space complexity
    public List<Integer> majorityElement1(int[] nums) {
        int candidate1 = 0, count1 = 0;
        int candidate2 = 0, count2 = 0;

        // Pass 1: find the two possible candidates
        for (int x : nums) {
            if (x == candidate1) {
                count1++;
            } else if (x == candidate2) {
                count2++;
            } else if (count1 == 0) {
                candidate1 = x;
                count1 = 1;
            } else if (count2 == 0) {
                candidate2 = x;
                count2 = 1;
            } else {
                count1--;
                count2--;
            }
        }

        // Pass 2: count their actual occurrences
        count1 = 0;
        count2 = 0;
        for (int x : nums) {
            if (x == candidate1) {
                count1++;
            } else if (x == candidate2) {
                count2++;
            }
        }

        List<Integer> result = new ArrayList<>();
        if (count1 > nums.length / 3) result.add(candidate1);
        if (count2 > nums.length / 3) result.add(candidate2);
        return result;
    }

    public static void main(String[] args) {
        MajorityElement2 me = new MajorityElement2();
        int[] nums = {3,2,3};
        System.out.println(me.majorityElement(nums)); // Output: [3]
        System.out.println(me.majorityElement1(nums)); // Output: [3]

        nums = new int[]{1,1,1,3,3,2,2,2};
        System.out.println(me.majorityElement(nums)); // Output: [1, 2]
        System.out.println(me.majorityElement1(nums)); // Output: [1, 2]
    }


}
