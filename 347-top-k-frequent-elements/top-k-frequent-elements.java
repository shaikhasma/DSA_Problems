/*
 brute force - map + sorting based on freq
 Time Complexity: O(N + U log U), where N is the number of elements in nums and U is the number of distinct values. Frequency counting takes O(N), while sorting the U distinct values takes O(U log U).

Space Complexity: O(U + k), because the frequency map and distinct-value list store U entries, while the result stores k values.
 

 Optimized approach - hashmap + priority queue
 
Time Complexity: O(N), where N is the number of elements in nums, because frequency counting, bucket construction, bucket filling, and result collection together require linear work.

Space Complexity: O(N), because the frequency map, bucket array, stored distinct values, and result can together use linear auxiliary space.
*/
class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> frequency = new HashMap<>();

        // Save one occurrence count for every value.
        for (int value : nums) {
            int count = frequency.getOrDefault(value, 0);
            frequency.put(value, count + 1);
        }

        PriorityQueue<int[]> minHeap = new PriorityQueue<>(
            (first, second) -> first[0] - second[0]
        );

        // Let every distinct value compete for the heap.
        for (int value : frequency.keySet()) {
            int count = frequency.get(value);
            minHeap.offer(new int[]{count, value});

            // An overflow contains one weak candidate.
            if (minHeap.size() > k) {
                minHeap.poll();
            }
        }

        int[] answer = new int[k];
        int index = 0;

        // Extract every retained top-frequency value.
        while (!minHeap.isEmpty()) {
            answer[index] = minHeap.poll()[1];
            index++;
        }

        return answer;
    }
}