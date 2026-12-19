class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> frequency = new HashMap<>();
 
        // Save one occurrence count for every value.
        for (int value : nums) {
            int count = frequency.getOrDefault(value, 0);
            frequency.put(value, count + 1);
        }
 
        ArrayList<Integer> values = new ArrayList<>();
 
        // Store every distinct value once for sorting.
        for (int value : frequency.keySet()) {
            values.add(value);
        }
 
        // Place larger saved frequencies first.
        values.sort((first, second) ->
            frequency.get(second) - frequency.get(first)
        );
 
        int[] answer = new int[k];
 
        // Copy only the first k sorted values.
        for (int index = 0; index < k; index++) {
            answer[index] = values.get(index);
        }
 
        return answer;
    }
}

/*
[1,1,1,2,2,3],


[1 - 3]
[2 - 2]
[3- 1]



*/