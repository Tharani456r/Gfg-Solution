//Replace Elements With Greatest Element On Right Side

class Solution {
    public int[] replaceElements(int[] arr) {
        for(int i = 0; i < arr.length; i++) {

            int max = -1;

            for(int j = i + 1; j < arr.length; j++) {

                if(arr[j] > max) {
                    max = arr[j];
                }

            }

            arr[i] = max;
        }
        return arr;
        
    }
} 

//Valid Anagram
class Day3 {
    public int[] replaceElements(int[] arr) {
        for(int i = 0; i < arr.length; i++) {

            int max = -1;

            for(int j = i + 1; j < arr.length; j++) {

                if(arr[j] > max) {
                    max = arr[j];
                }

            }

            arr[i] = max;
        }
        return arr;
        
    }
} 


//Is Subsequence

class Day3{
    public boolean isSubsequence(String s, String t) {
        int i = 0;
        int j = 0;

        while (i < s.length() && j < t.length()) {
            if (s.charAt(i) == t.charAt(j)) {
                i++;
            }
            j++;
        }

        return i == s.length();
    }
}