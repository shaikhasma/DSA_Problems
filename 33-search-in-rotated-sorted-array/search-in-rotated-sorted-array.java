class Solution {
    public int search(int[] nums, int target) {
        int low = 0;
        int high = nums.length - 1;

        while(low <= high){
            int mid = (high + low) / 2;
            
            if(nums[mid] == target)
                return mid;
            
            // is left sorted or not
            if(nums[low] <= nums[mid]){
                //is target lie in left part or not
                if(nums[low] <= target && target <= nums[mid] ){
                    high = mid - 1;
                }else{
                    low = mid + 1;
                }

            }else{
                //right part sorted
                if(nums[mid] <= target && target <= nums[high] ){
                    low = mid + 1;
                }else{
                    high = mid - 1;
                }
            }
        }

        return -1;
    }
}