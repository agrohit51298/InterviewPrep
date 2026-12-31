package com.rohit.prep.DSA.problems.arrays;

import java.util.HashSet;
import java.util.Set;

public class LongestSubString {

    //Brute force solution
    public int lengthOfLongestSubstring(String s) {
        int maxLength = 0;
        for(int i=0;i<s.length();i++){
            StringBuilder sb = new StringBuilder();
            for(int j=i;j<s.length();j++){
                if(sb.indexOf(String.valueOf(s.charAt(j)))==-1){
                    sb.append(s.charAt(j));
                }else{
                    break;
                }
            }
            maxLength = Math.max(maxLength, sb.length());
        }
        return maxLength;
    }

    //Optimized solution using sliding window technique
    public int lengthOfLongestSubstring1(String s) {
        int maxLength = 0;
        Set<Character> chars = new HashSet<>();
        int l=0;
        int r=0;
        while(r<s.length()){
            if(chars.add(s.charAt(r))){
                r++;
            }else{
                chars.remove(s.charAt(l));
                l++;
            }
            maxLength=Math.max(maxLength,chars.size());
        }

        return maxLength;
    }

}
