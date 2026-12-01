class Solution {
    public int[] runningSum(int[] nums) {
        int i=0;
        do {
             if(i<nums.length-1)
              nums[i+1] = nums[i] + nums[i+1];
            i++;
        } while (i < nums.length-1);
        return nums;
    }
}