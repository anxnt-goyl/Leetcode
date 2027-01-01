class Solution {
    public List<Integer> majorityElement(int[] nums) {
        List<Integer> arr = new ArrayList<Integer>();
        int k = Math.floorDiv(nums.length,3);
        for(int i =0;i<nums.length;i++){
            if(!arr.contains(nums[i])){
                int c =0;
                for(int j = i+1;j<nums.length;j++){
                    if(nums[j] == nums[i]) c++;
                }
                if(c>= k) arr.add(nums[i]);
            }
        }
        return arr;   
    }
}