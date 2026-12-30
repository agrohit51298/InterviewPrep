package com.rohit.prep.DSA.problems.arrays;

public class MergeSortedArray {

    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int l = m - 1;       // last real value in nums1
        int r = n - 1;       // last value in nums2
        int i = m + n - 1;   // last slot in nums1

        while (r >= 0) {
            if (l >= 0 && nums1[l] > nums2[r]) {
                nums1[i--] = nums1[l--];
            } else {
                nums1[i--] = nums2[r--];
            }
        }
    }

    public static void main(String[] args) {
        MergeSortedArray msa = new MergeSortedArray();
        int[] nums1 = {1, 2, 3, 0, 0, 0};
        int m = 3;
        int[] nums2 = {2, 5, 6};
        int n = 3;

        msa.merge(nums1, m, nums2, n);
        System.out.print("Merged array: ");
        for (int num : nums1) {
            System.out.print(num + " ");
        }
    }

}
