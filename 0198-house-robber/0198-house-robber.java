class Solution {
    public int rob(int[] nums) {

        //in this one we cant rob 2 adjacent house,
        //so we decide do we rob this house? of yes add that to two house ago (prev2 plus num)
        //if we dont rob we skip and we keep profit till last house  (prev1)
       int prev1=0;
       int prev2=0;
       for(int num: nums){
        int curr= Math.max(prev1, prev2+num);
        prev2= prev1;
        prev1=curr;
       }
return prev1;
        
    }
}