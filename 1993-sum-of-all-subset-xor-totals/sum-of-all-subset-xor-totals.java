class Solution {
    public int subsetXORSum(int[] nums) {
        return helper(nums,0,0);
    }

    public int helper(int[] nums, int total, int index){
        if(index ==  nums.length){
            return total;
        }

        int currentTotal = 0;

        currentTotal +=  helper(nums, total ^ nums[index], index + 1);
        currentTotal += helper(nums, total, index + 1);

        return currentTotal;
    }


}