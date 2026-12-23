class Solution {
    public int missingNumber(int[] nums) {
        int range =nums.length;
        Set<Integer> hs=new HashSet<>();
        for(int num:nums){
            hs.add(num);
        }
        for(int i=0;i<=range;i++){
            if(!hs.contains(i)){
                return i;
            }
        }
        return -1;
        
    }
}
