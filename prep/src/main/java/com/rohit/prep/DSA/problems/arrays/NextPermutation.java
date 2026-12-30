package com.rohit.prep.DSA.problems.arrays;

import java.util.Arrays;

public class NextPermutation {

    //Brute Force Approach
    public void nextPermutation(int[] nums) {

        int spot = -1;
        int len =  nums.length-1;
        for(int i=len; i>0; i--){
            if(nums[i]>nums[i-1]) {
                spot = i-1;
                break;
            }
        }

        if(spot>=0){
            for(int j=len; j>spot ;j--) {
                if(nums[spot]<nums[j]){
                    int temp =  nums[j];
                    nums[j] = nums[spot];
                    nums[spot] = temp;
                    break;
                }
            }
        }
        Arrays.sort(nums, spot+1, len+1);
    }

    //Optimized Approach


}
