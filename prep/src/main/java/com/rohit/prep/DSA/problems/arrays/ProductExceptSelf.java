package com.rohit.prep.DSA.problems.arrays;

public class ProductExceptSelf {

    public int[] productExceptSelf(int[] nums) {
        int[] prefixArray = new int[nums.length];
        int[] suffixArray = new int[nums.length];
        int[] result = new int[nums.length];
        int product = 1;
        for(int i=0; i<nums.length;i++){
            prefixArray[i]=product;
            product=product*nums[i];
        }
        product=1;
        for(int i=nums.length-1; i>=0;i--){
            suffixArray[i]=product;
            product=product*nums[i];
        }
        for(int i=0;i<nums.length;i++){
            result[i]=suffixArray[i]*prefixArray[i];
        }
        return result;
    }

    //O(1) space complexity solution
    public int[] productExceptSelf1(int[] nums) {
        int[] result = new int[nums.length];

        int prefix = 1;
        for (int i = 0; i < nums.length; i++) {
            result[i] = prefix;        // product of everything left of i
            prefix *= nums[i];
        }

        int suffix = 1;
        for (int i = nums.length - 1; i >= 0; i--) {
            result[i] *= suffix;       // times everything right of i
            suffix *= nums[i];
        }
        return result;
    }

}
