
class Solution {
    public int totalSteps(int[] nums) {

        int n = nums.length;

        int[] valueStack = new int[n];
        int[] stepsStack = new int[n];

        int top = -1;
        int maxSteps = 0;

        for(int num : nums) {

            int steps = 0;

            // Step 1: Remove all smaller or equal elements
            while(top >= 0) {

                if(valueStack[top] > num) {
                    break;
                }

                // Keep the maximum deletion time
                steps = Math.max(steps, stepsStack[top]);

                top--;
            }

            // Step 2: Check whether a greater element exists on the left
            if(top == -1) {
                steps = 0;  // Current element will never be deleted
            }
            else {
                steps = steps + 1;  // Current element will be deleted
            }

            // Step 3: Update maximum deletion steps
            maxSteps = Math.max(maxSteps, steps);

            // Step 4: Push current element into stack
            top++;
            valueStack[top] = num;
            stepsStack[top] = steps;
        }

        return maxSteps;
    }
}
