class Solution {
    public int singleNumber(int[] nums) {
        int xor = 0;
        for(int index = 0; index < nums.length; index++){
            xor ^= nums[index];
        }
        return xor;
    }
}