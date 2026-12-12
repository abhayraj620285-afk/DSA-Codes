package SlidingWindow;
import java.util.*;
public class maxSubArray {

    // We use HashMap because we have to maintain the count of duplicate ele
    // Use fixed size SW because k is given
    // Maintain dup count to remove the redundant map traversal to find dup element

    public long maximumSubarraySum(int[] nums, int k) {
        HashMap<Integer,Integer> mp = new HashMap<>();
        long max = Integer.MIN_VALUE;
        long sum = 0;
        int i=0;
        int j=0;
        int dup = 0;
        for(j=0;j<k;j++){
            sum+=nums[j];
            mp.put(nums[j],mp.getOrDefault(nums[j],0)+1);
            if(mp.get(nums[j])>1) dup++;
        }
        if(dup==0) max = Math.max(max,sum);
        while(j<nums.length){
            sum-=nums[i];
            if(mp.get(nums[i])>1){
                dup--;
            }
            mp.put(nums[i],mp.get(nums[i])-1);
            sum+=nums[j];
            mp.put(nums[j],mp.getOrDefault(nums[j],0)+1);
            if(mp.get(nums[j])>1) dup++;
            if(dup==0) max = Math.max(max,sum);
            i++;
            j++;
        }
        return max==Integer.MIN_VALUE ? 0 : max;
    }
}
