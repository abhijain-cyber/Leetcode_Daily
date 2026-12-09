class Solution {
    public boolean FindLeft(int[] nums, int idx, int val){
        for(int i=0; i<idx; i++){
            if(nums[i] == val){
                return false;
            }
        }
        return true;
    }

    public boolean FindRight(int nums[], int idx, int val){
        for(int i=idx+1; i<nums.length; i++){
            if(nums[i] == val){
                return false;
            }
        }
        return true;
    }

    public boolean isMiddleElementUnique(int[] nums) {
        int idx = nums.length/2;
        int val = nums[idx];

        return FindLeft(nums, idx, val) && FindRight(nums,idx,val);
    }
}