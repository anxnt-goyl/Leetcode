class Solution {
    public int majorityElement(int[] nums) {
        int cntr = 0;
        int ele = nums[0];
        for(int i =0;i<nums.length;i++){
            if(nums[i] == ele)   cntr ++;
            else cntr--;
            if(cntr == 0){
                ele = nums[i+1];
            }
        }
        return ele;
    }
}