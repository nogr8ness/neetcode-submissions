class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        //HashMap for counting frequencies
        Map<Integer, Integer> map = new HashMap<>();
        for(int i = 0; i < nums.length; i++) {
            if(!map.containsKey(nums[i]))
                map.put(nums[i], 1);
            else
                map.put(nums[i], map.get(nums[i]) + 1);
        }

        //Min Heap (PriorityQueue) 
        PriorityQueue<int[]> heap = new PriorityQueue<>((a, b) -> a[0] - b[0]);
        for(Map.Entry<Integer, Integer> entry : map.entrySet()) {
            heap.offer(new int[]{entry.getValue(), entry.getKey()});

            //If heap is too large, trim least frequent element
            if(heap.size() > k)
                heap.poll();
        }

        int[] ans = new int[k];
        for(int i = 0; i < k; i++) {
            ans[i] = heap.poll()[1];
        }

        return ans;
    }
}
