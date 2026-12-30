package com.rohit.prep.DSA.problems.arrays;

import java.util.*;

public class GroupAnagrams {

    //brute force approach
    public List<List<String>> groupAnagrams(String[] strs) {

        List<List<String>> result;
        List<String> sorted = new ArrayList<>();

        for (String str : strs) {
            char[] c = str.toCharArray();
            Arrays.sort(c);
            sorted.add(new String(c));
        }
        Map<String,List<String>> map = new HashMap<>();
        for(int i=0;i<sorted.size();i++) {
            List<String> sub = new ArrayList<>();
            sub.add(strs[i]);
            for(int j=i+1;j<sorted.size();j++){
                if(sorted.get(i).equals(sorted.get(j))){
                    sub.add(strs[j]);
                }
            }
            if(!map.containsKey(sorted.get(i))){
                map.put(sorted.get(i),sub);
            }
        }
        result=new ArrayList<>(map.values());
        return result;
    }

    //optimized approach
    public List<List<String>> groupAnagrams1(String[] strs) {

        List<List<String>> result;
        Map<String,List<String>> map = new HashMap<>();

        for(String word : strs) {
            char[] c = word.toCharArray();
            Arrays.sort(c);
            String key = new String(c);
            List<String> sub = new ArrayList<>();
            if(map.containsKey(key)) {
                sub=map.get(key);
            }
            sub.add(word);
            map.put(key,sub);
        }
        result=new ArrayList<>(map.values());
        return result;
    }

    public static void main(String[] args) {

        GroupAnagrams ga = new GroupAnagrams();
        String[] strs = {"eat", "tea", "tan", "ate", "nat", "bat"};
        List<List<String>> result = ga.groupAnagrams1(strs);
        System.out.println(result); // Output: [[eat, tea, ate], [tan, nat], [bat]]
    }
}
