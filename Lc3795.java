package Piyush;

import java.util.HashMap;

public class Lc3795 {
    static void main(String[] args) {
        int[] nums = {5,5,4};
        System.out.println(minLength(nums,5));
    }
    static int minLength(int[] nums, int k) {
        int minl = Integer.MAX_VALUE;
        HashMap<Integer,Integer> mpp = new HashMap<>();
        int l = 0, r = 0, n = nums.length;
        int sum = 0;
        while(r<n) {
            if(mpp.size()==0 || !mpp.containsKey(nums[r])) sum += nums[r];
            mpp.put(nums[r],mpp.getOrDefault(nums[r],0)+1);

            while(sum>=k) {
                minl = Math.min(minl,r-l+1);
                if(mpp.get(nums[l])==1) sum -= nums[l];
                mpp.put(nums[l],mpp.get(nums[l])-1);
                l+=1;
            }
            r+=1;
        }
        return minl;
    }
}
