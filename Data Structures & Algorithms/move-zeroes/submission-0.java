class Solution {
    public void moveZeroes(int[] nums) {
        int l=0;
        for(int r=0;r<nums.length;r++){
            if(nums[r]!=0){ // when a non zero is encountered
                nums[l] = nums[r]; //copy the non zero to left
                l++; //increment left after every copy.
            }//all non zeroes copied
        }
        while(l<nums.length){ //all remaining are zeros so just put zeroes to the right
            nums[l++]=0;
        }
    }
}