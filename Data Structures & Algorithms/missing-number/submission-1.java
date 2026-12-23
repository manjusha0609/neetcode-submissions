class Solution {
    public int missingNumber(int[] nums) {
        //use math
        int range =nums.length;
        int ans=range; //include last number in range too
        for(int i=0;i<range;i++){
            ans+=i; //numbers sum since all numbers will be there from 0 to range
            ans-=nums[i]; // will give us the missing number at the end of loop
        }
        return ans;
        
    }
}
