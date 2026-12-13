class Solution {
    public int numberOfSubarrays(int[] nums, int k) {
        return atMost(nums, k) - atMost(nums, k - 1);
    }
    public int atMost(int[] nums, int k) {
       int left=0;
       int count=0;
       int ans=0;

//start expanding
       for(int right=0; right<nums.length;right++) {

        //we count odd no
        if(nums[right]%2!=0){
            count++;
        }

        //if odd nos are more than k we shrinkk
        while(count>k){
            //if removed element is odd then count minus hoga (odd no kam hogye)
           if(nums[left]%2!=0){
            count--;
           }
           left++;
        }
        ans= ans+right-left+1;
       }
       return ans;
    }
}