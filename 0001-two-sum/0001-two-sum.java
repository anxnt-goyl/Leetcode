class Solution {
    public int[] twoSum(int[] nums, int target) {
        int[] ans = new int[2];
        HashMap<Integer , Integer> hm = new HashMap<Integer , Integer>(); 
        for(int i =0;i<nums.length;i++){
            hm.put(nums[i],i);
        }
        for(int i =0;i<nums.length;i++){
            int a = target - nums[i];
            if(hm.containsKey(a) && hm.get(a) != i) {
                ans[0] = i;
                ans[1] = hm.get(a);
                return ans;
            }
        }
        return ans;
    }
} 