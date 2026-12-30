package com.rohit.prep.DSA.problems.arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class FourSum {

    public List<List<Integer>> fourSum(int[] nums, int target) {
        List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(nums);
        int next,mid,high;

        for(int i=0; i<nums.length-3;i++){
            if(i>0 && nums[i]==nums[i-1]){
                continue;
            }
            for(next=i+1;next<nums.length-2;next++){
                if(next>i+1 && nums[next]==nums[next-1]){
                    continue;
                }
                mid=next+1;
                high=nums.length-1;
                while(mid<high){
                    long sum = (long) nums[i]+nums[next]+nums[mid]+nums[high];
                    if(sum<target){
                        mid++;
                    }else if(sum>target){
                        high--;
                    }else{
                        result.add(List.of(nums[i],nums[next],nums[mid],nums[high]));
                        high--;
                        mid++;
                        while(mid<high && (nums[mid]==nums[mid-1])){
                            mid++;
                        }
                    }
                }
            }
        }
        return result;
    }

    public static void main(String[] args) {
        FourSum fs = new FourSum();
        int[] nums = {1, 0, -1, 0, -2, 2};
        int target = 0;
        List<List<Integer>> result = fs.fourSum(nums, target);
        System.out.println("Quadruplets: " + result); // Output: Quadruplets: [[-2, -1, 1, 2], [-2, 0, 0, 2], [-1, 0, 0, 1]]
    }

}
