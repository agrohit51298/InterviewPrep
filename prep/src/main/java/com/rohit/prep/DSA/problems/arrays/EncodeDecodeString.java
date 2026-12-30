package com.rohit.prep.DSA.problems.arrays;

import java.util.ArrayList;
import java.util.List;

public class EncodeDecodeString {

    public String encode(List<String> strs) {
        StringBuilder sb = new StringBuilder();
        for(String s:strs){
            sb.append(s.length()).append("#").append(s);
        }
        return sb.toString();
    }

    public List<String> decode(String str) {
        List<String> result = new ArrayList<>();
        char[] chars = str.toCharArray();
        int i=0;
        while (i < str.length()) {
            int j = i;
            while (str.charAt(j) != '#') {   // find the end of the length
                j++;
            }
            int len = Integer.parseInt(str.substring(i, j));
            int start = j + 1;               // word begins after '#'
            int end = start + len;           // exclusive
            result.add(str.substring(start, end));
            i = end;                         // next length begins here
        }
        return result;
    }

    public static void main(String[] args) {
        EncodeDecodeString eds = new EncodeDecodeString();
        List<String> strs = List.of("hello", "world", "this", "is", "a", "test");
        String encoded = eds.encode(strs);
        System.out.println("Encoded: " + encoded);
        List<String> decoded = eds.decode(encoded);
        System.out.println("Decoded: " + decoded);
    }

}
