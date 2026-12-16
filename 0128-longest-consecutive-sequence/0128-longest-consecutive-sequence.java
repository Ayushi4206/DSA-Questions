import java.util.*;
class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet <Integer> set = new HashSet<>();
        for(int i=0;i<nums.length;i++){
            set.add(nums[i]);
        }
         int maxlen = 0;
        for(int i : set){
            if(!set.contains(i-1)){
                int curr=i;
                int len=1;
                while(set.contains(curr+1)){
                    curr++;
                    len++;
                }
                maxlen=Math.max(maxlen, len);
            }
        }
       return maxlen;
    }
}