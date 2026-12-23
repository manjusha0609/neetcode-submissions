class Solution {
    public int[] twoSum(int[] nums, int target) {
        int[] result= new int[2];
        Hashtable<Integer,Integer> ht= new Hashtable<>();
        for(int i=0;i<nums.length;i++){
            if(!ht.containsKey(nums[i])){
                ht.put(target-nums[i],i);
            }
            else{
                result[1]=i;
                result[0]=ht.get(nums[i]);
                break;
            }
        }
        return result;
        
    }
}
