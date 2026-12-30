package com.rohit.prep.DSA.problems.arrays;

public class ValidPalindrome {

    public boolean isPalindrome(String s) {
        int l = 0, h = s.length() - 1;

        while (l < h) {
            char a = s.charAt(l);
            char b = s.charAt(h);

            if (!Character.isLetterOrDigit(a)) {
                l++;
            } else if (!Character.isLetterOrDigit(b)) {
                h--;
            } else if (Character.toLowerCase(a) != Character.toLowerCase(b)) {
                return false;
            } else {
                l++;
                h--;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        ValidPalindrome vp = new ValidPalindrome();
        String s = "A man, a plan, a canal: Panama";
        System.out.println(vp.isPalindrome(s)); // Output: true

        s = "race a car";
        System.out.println(vp.isPalindrome(s)); // Output: false
    }

}
