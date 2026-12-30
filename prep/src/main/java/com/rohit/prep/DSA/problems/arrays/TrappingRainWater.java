package com.rohit.prep.DSA.problems.arrays;

public class TrappingRainWater {

    //Time Complexity: O(n) and Space Complexity: O(n)
    public int trap(int[] height) {
        int[] leftMax = new int[height.length];
        int[] rightMax = new int[height.length];
        int water = 0;
        for(int i=0;i<height.length;i++){
            if(i==0){
                leftMax[i]=height[i];
            }else{
                leftMax[i]=Math.max(leftMax[i-1],height[i]);
            }
        }

        for(int i=height.length-1;i>=0;i--){
            if(i==height.length-1){
                rightMax[i]=height[i];
            }else{
                rightMax[i]=Math.max(rightMax[i+1],height[i]);
            }
        }

        for(int i=0;i<height.length;i++){
            water+=(Math.min(leftMax[i],rightMax[i])-height[i]);
        }
        return water;
    }

    //Time Complexity: O(n) and Space Complexity: O(1)
    public int trap1(int[] height) {
        int l = 0;
        int r = height.length-1;
        int leftMax = height[l];
        int rightMax = height[r];
        int water = 0;

        while(l<r){
            if(leftMax<rightMax){
                l++;
                leftMax=Math.max(leftMax,height[l]);
                water+=leftMax-height[l];
            }else{
                r--;
                rightMax=Math.max(rightMax,height[r]);
                water+=rightMax-height[r];
            }
        }
        return water;
    }

    public static void main(String[] args) {
        TrappingRainWater trw = new TrappingRainWater();
        int[] height = {0,1,0,2,1,0,1,3,2,1,2,1};
        System.out.println("Trapped water: " + trw.trap(height)); // Output: 6
        System.out.println("Trapped water (optimized): " + trw.trap1(height)); // Output: 6
    }

}
