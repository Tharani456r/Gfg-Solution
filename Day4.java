//Append Characters to String to Make Subsequence

public class Day4 {
    class Solution {
    public int appendCharacters(String s, String t) {
        int i = 0;
        int j = 0;

        while(i < s.length() && j < t.length()) {

            if(s.charAt(i) == t.charAt(j)) {
                j++;
            }

            i++;
        }

        return t.length() - j;
    }
} 
}

//Length Of Last Word


class Solution {
    public int lengthOfLastWord(String s) {

        int length = 0;
        int i = s.length() - 1;

        while(i >= 0 && s.charAt(i) == ' ') {
            i--;
        }

        while(i >= 0 && s.charAt(i) != ' ') {
            length++;
            i--;
        }

        return length;
    }
} 


//Max Consecutive Ones

//class Day4{
    public int findMaxConsecutiveOnes(int[] nums) {
       int count =0;
       int max=0;
       for(int i=0;i<nums.length;i++){
          if(nums[i]==1){
            count++;
            if(count>max){
                max=count;
            }
          }  
          else{
                count=0;
          }
        
       } 
        return max;
    }
