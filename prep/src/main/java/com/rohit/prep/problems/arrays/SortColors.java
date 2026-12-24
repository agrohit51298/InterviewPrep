package com.rohit.prep.problems.arrays;

import java.util.ArrayList;
import java.util.List;

public class SortColors {

    public void sortColors(int[] nums) {

        int countRed = 0;
        int countWhite = 0;

        for(int x:nums) {
            if(x==0) countRed++;
            else if(x==1) countWhite++;
        }

        for(int i=0; i<nums.length; i++){
            if(i<countRed) nums[i]=0;
            else if(i<countRed+countWhite) nums[i]=1;
            else nums[i]=2;
        }

    }

    //Dutch National Flag Algorithm
    public void sortColors1(int[] nums) {
        int low = 0, mid = 0, high = nums.length - 1;
        while(mid<=high) {
            int temp=0;
            if(nums[mid]==0) {
                temp=nums[low];
                nums[low]=nums[mid];
                nums[mid]=temp;
                mid++;
                low++;
            } else if(nums[mid]==1){
                mid++;
            } else {
                temp=nums[high];
                nums[high]=nums[mid];
                nums[mid]=temp;

                high--;
            }
        }
    }

    public static void main(String[] args) {
        SortColors sc = new SortColors();
        int[] nums = {2, 0, 2, 1, 1, 0};
        sc.sortColors1(nums);
        System.out.print("Sorted colors: ");
        for (int num : nums) {
            System.out.print(num + " ");
        }
    }
}
