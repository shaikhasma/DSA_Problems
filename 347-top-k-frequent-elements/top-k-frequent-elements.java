/*
 brute force - map + sorting based on freq

 Time Complexity: O(N + U log U), where N is the number of elements in nums and U is the number of distinct values. Frequency counting takes O(N), while sorting the U distinct values takes O(U log U).

Space Complexity: O(U + k), because the frequency map and distinct-value list store U entries, while the result stores k values.
*/
class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        
        Map<Integer, Integer> freq = new HashMap<>();
        List<Integer> keys = new ArrayList<>();

        //1: Fill all in map with frequency
        for(int index = 0; index < nums.length; index++){
            if(freq.containsKey(nums[index])){
               int count = freq.get(nums[index]) + 1;
               freq.put(nums[index], count);
            }else{
                keys.add(nums[index]);
                freq.put(nums[index], 1);
            }
        }

        // sort keys on frequency
        keys.sort((a, b) -> 
            freq.get(b) - freq.get(a)
        );

        int[] ans = new int[k];
        for(int index = 0; index < k ; index++){
            ans[index] = keys.get(index);
        }

        return ans;
    }
}