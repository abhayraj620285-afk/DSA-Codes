package SlidingWindow;

import java.io.IO;

// Approach for Dynamic size Sliding Window
// Smallest Subarray with sum>=target

// How to identify Sliding Window
// -> Asked for max/min/count within a continuous range

public class DynamicWindow {
    static void main() {
        int[] arr = {2,3,1,2,4,3};
        int target = 7;
        int min = Integer.MAX_VALUE;
        int i = 0;
        int j = 0;
        int n = arr.length;
        int sum = 0;
        while(j<n){
            sum+=arr[j];
            while(sum>=target){
                min = Math.min(min,j-i+1);
                sum-=arr[i];
                i++;
            }
            j++;
        }
        IO.println(min);
    }
}

// Fixed size Template ==>

//sliding_window_dynamic(arr, condition):
//left = O
//        result = window
//for i in range (k, len (arr)):
//window = add arr [:] to window
//window = subtract arr[i - k] from window
//result = best (fasult, window)
//return result

// Dynamic size Template ==>

//sliding_window_dynamic(arr, condition);
//left = O
//result = ???
//        for right in range(len(arr)):
//        # expand window
//while condition satisfied:
//result = process result between left and right
//shrink window
//return result