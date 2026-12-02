class Solution {
    public int lastStoneWeight(int[] stones) {

        //Max Heap
        PriorityQueue<Integer> queue = new PriorityQueue<>(Collections.reverseOrder());

        //Add elements to heap
        for(int i : stones) {
            queue.add(i);
        }

        while(queue.size() > 1) {
            int stone1 = queue.poll();
            System.out.println(stone1);

            int stone2 = queue.poll();
            System.out.println(stone2);

            //If not equal weight, add (stone1 - stone2) back in
            //Otherwise, do nothing (both stones are destroyed)
            if(stone1 != stone2) {
                queue.add(stone1 - stone2);
            }
        }

        if(queue.size() == 1) 
            return queue.poll();
        else 
            return 0;
    }
}
