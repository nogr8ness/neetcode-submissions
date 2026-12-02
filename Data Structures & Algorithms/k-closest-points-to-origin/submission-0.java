class Solution {
    public int[][] kClosest(int[][] points, int k) {

        //Max Heap
        PriorityQueue<double[]> queue = new PriorityQueue<>((a, b) -> Double.compare(a[2], b[2]));
        
        for(int i = 0; i < points.length; i++) {
            double dist = 
                Math.sqrt(Math.pow(points[i][0], 2) + Math.pow(points[i][1], 2));
            
            queue.add(new double[]{points[i][0], points[i][1], dist});
        }

        int[][] ans = new int[k][2];

        System.out.println(queue.peek()[0]);

        for(int i = 0; i < k; i++) {
            double[] temp = queue.poll();
            ans[i] = new int[]{(int)temp[0], (int)temp[1]};
        }

        return ans;
    }
}
