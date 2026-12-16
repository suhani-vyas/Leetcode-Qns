class Solution {
    public int splitArray(int[] nums, int k) {
        int low=0;
        int high=0;

        for(int i=0;i<nums.length;i++){
            low=Math.max(low, nums[i]);
            high=high+nums[i];
        }
        while(low<high){
            int mid=low+(high-low)/2;
            
            int sum=0;
            int count=1;

            for (int i = 0; i < nums.length; i++) {
            //now we check if we can add this current element to this subaraay or dpes ot exceed the maxsum(mid)
         if(sum+nums[i]>mid){
            count++; //matlab ek naya subarray bana hai toh count +1 hogya
            sum=nums[i];
         } else {
            //if we can add
            sum=sum+nums[i];
         }
        }
        if(count<=k){
          high=mid;
          //this can be possible ans and lets try finding min of max sum
        
        } else{
            //our mid is too small so we move right
            low=mid+1;
        }
        }
        //when low==high thats when we'll get our mid or the perfect sum
        return low;
    }
}