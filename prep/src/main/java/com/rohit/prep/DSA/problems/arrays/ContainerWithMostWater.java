package com.rohit.prep.DSA.problems.arrays;

public class ContainerWithMostWater {

    public int maxArea(int[] heights) {
        int area = 0;
        int l=0;
        int r=heights.length-1;

        while (l < r) {
            int height = Math.min(heights[l], heights[r]);
            area = Math.max(area, height * (r - l));

            while (l < r && heights[l] <= height) l++;
            while (l < r && heights[r] <= height) r--;
        }
        return area;
    }

    public static void main(String[] args) {
        ContainerWithMostWater c = new ContainerWithMostWater();
        int[] heights = {1,8,6,2,5,4,8,3,7};
        System.out.println("Maximum area: " + c.maxArea(heights)); // Output: 49
    }

}
