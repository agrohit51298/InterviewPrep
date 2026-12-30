package com.rohit.prep.DSA.problems.arrays;

import java.util.HashMap;
import java.util.Map;

class MajorityElement {

    public int majorityElement(int[] nums) {
        Map<Integer,Integer> freq = new HashMap<>();

        for(int i:nums){
            freq.put(i,freq.getOrDefault(i,0)+1);
        }
        int maxelement = 0;
        int maxcount = 0;
        for(Map.Entry<Integer,Integer> e : freq.entrySet()){
            if(e.getValue()>maxcount){
                maxelement=e.getKey();
                maxcount=e.getValue();
            }
        }
        return maxelement;
    }

    public int majorityElement1(int[] nums) {
        Map<Integer, Integer> freq = new HashMap<>();

        for (int x : nums) {
            if (freq.merge(x, 1, Integer::sum) > nums.length / 2) {
                return x;
            }
        }
        return -1; // This line should never be reached if the input is valid
    }

    public static void main(String[] args) {
        MajorityElement me = new MajorityElement();
        int[] nums = {3,2,3};
        System.out.println(me.majorityElement(nums)); // Output: 3
        System.out.println(me.majorityElement1(nums)); // Output: 3
    }
}