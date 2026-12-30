package com.rohit.prep.DSA.problems.arrays;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.lang.Integer;

public class TopKFreqElements {

    //My approach
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();
        int[] result = new int[k];
        for (int x : nums) {
            map.put(x, map.getOrDefault(x, 0) + 1);
        }
        ArrayList<Integer> keys = new ArrayList<>(map.keySet());
        keys.sort((a, b) -> Integer.compare(map.get(b), map.get(a)));

        for (int i = 0; i < k; i++) {
            result[i] = keys.get(i);
        }
        return result;
    }

    //Optimized approach
    public int[] topKFrequent1(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();
        int[] result = new int[k];
        for (int x : nums) {
            map.put(x, map.getOrDefault(x, 0) + 1);
        }

        List<Integer>[] bucket = new List[nums.length + 1];

        for (int x : map.keySet()) {
            int f = map.get(x);
            if (bucket[f] == null) {
                bucket[f] = new ArrayList<>();
            }
            bucket[f].add(x);
        }

        int count = 0;

        for (int f = nums.length; f > 0 && count < k; f--) {
            if (bucket[f] == null) continue;
            for (int x : bucket[f]) {
                result[count] = x;
                count++;
                if (count == k) break;
            }
        }
        return result;
    }

    public static void main(String[] args) {
        TopKFreqElements topK = new TopKFreqElements();
        int[] nums = {1, 1, 1, 2, 2, 3};
        int k = 2;
        int[] result = topK.topKFrequent1(nums, k);
        System.out.print("Top " + k + " frequent elements: ");
        for (int num : result) {
            System.out.print(num + " ");
        }
    }
}
