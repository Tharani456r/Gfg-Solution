//Indexes of Subarray Sum

import java.util.*;
public class Day1{
    static ArrayList<Integer> subarraySum(int[] arr, int target) {
        ArrayList<Integer> result = new ArrayList<>();
        
        int start = 0;
        int sum = 0;

        for (int end = 0; end < arr.length; end++) {
            sum += arr[end];

            while (sum > target && start <= end) {
                sum -= arr[start];
                start++;
            }

            if (sum == target) {
                result.add(start + 1); // 1-based index
                result.add(end + 1);
                return result;
            }
        }

        result.add(-1);
        return result;
    }
//}

//Missing in Array
 
class Solution {
     int missingNum(int arr[]) {
        
        long n = arr.length + 1;  
        long total = n * (n + 1) / 2;
        
        long sum = 0;
        
        for(int i = 0; i < arr.length; i++)
        {
            sum += arr[i];
        }
        
        return (int)(total - sum);
    }
}

//Second Largest
 public int getSecondLargest(int[] arr) {   

        int first = -1;
        int second = -1;

        for(int i = 0; i < arr.length; i++)
        {
            if(arr[i] > first)
            {
                second = first;
                first = arr[i];
            }
            else if(arr[i] > second && arr[i] != first)
            {
                second = arr[i];
            }
        }

        return second;
    }
}