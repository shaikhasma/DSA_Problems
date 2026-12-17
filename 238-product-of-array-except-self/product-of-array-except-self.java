class Solution {
    public int[] productExceptSelf(int[] nums) {

        int n = nums.length;
        int[] answer = new int[n];

        Arrays.fill(answer, 1);

        int left = 1;
        int right = 1;

        for(int i = 0; i < n; i++) {

            answer[i] *= left;
            answer[n - 1 - i] *= right;

            left *= nums[i];
            right *= nums[n - 1 - i];
        }

        return answer;
    }
}