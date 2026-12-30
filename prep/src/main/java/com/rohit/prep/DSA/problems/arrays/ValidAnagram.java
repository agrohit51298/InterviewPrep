package com.rohit.prep.DSA.problems.arrays;

import java.util.HashMap;
import java.util.Map;

public class ValidAnagram {

    public boolean isAnagram(String s, String t) {
        if(s.length()!=t.length()) return false;

        Map<Character,Integer> elements=new HashMap<>();
        for(int i=0;i<s.length();i++){
            elements.merge(s.charAt(i),1,Integer::sum);
            elements.merge(t.charAt(i),-1,Integer::sum);
        }

        for(int i:elements.values()){
            if(i!=0) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        ValidAnagram va = new ValidAnagram();
        String s = "anagram";
        String t = "nagaram";
        System.out.println(va.isAnagram(s, t)); // Output: true

        s = "rat";
        t = "car";
        System.out.println(va.isAnagram(s, t)); // Output: false
    }

}
