class Solution {
    public int minSubArrayLen(int target, int[] nums) {
       int left = 0;
       int right = 0;

       int sum = 0;
       int minLen = Integer.MAX_VALUE;

       while(right <= nums.length - 1){
        sum += nums[right];

        while(sum >= target){
            int len = right - left + 1;
            minLen = Math.min(minLen , len);
            sum -= nums[left];
            left++;
        }
        right++;
       }

       return minLen == Integer.MAX_VALUE ? 0 : minLen;

    }
}