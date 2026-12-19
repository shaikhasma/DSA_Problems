class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        
        Map<Integer, Integer> freq = new HashMap<>();

        //1: Fill all in map with frequency
        for(int index = 0; index < nums.length; index++){
            if(freq.containsKey(nums[index])){
               int count = freq.get(nums[index]) + 1;
               freq.put(nums[index], count);
            }else{
                freq.put(nums[index], 1);
            }
        }

        List<Integer> keys = new ArrayList<>();
        for(int key : freq.keySet()){
            keys.add(key);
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