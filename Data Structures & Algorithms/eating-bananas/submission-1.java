class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        /*
            example piles: 1, 4, 1, 2, 3

            h=11, k=1
            h=5, k=4

            h=6, k=3
        */

        //Find max value of array
        int max = 0;
        for(int i = 0; i < piles.length; i++) {
            if(piles[i] > max)
                max = piles[i];
        }

        //Binary search for eating rate
        int left = 1;
        int right = max;

        int closestEatingRate = Integer.MAX_VALUE;

        while(left <= right) {
            int eatingRate = (left + right) / 2;
            int hours = 0;

            System.out.println(left + " " + right);
            System.out.println(eatingRate);

            for(int i = 0; i < piles.length; i++) {
                hours += (int) Math.ceil((double)piles[i] / eatingRate);
            }

            if(hours > h) {
                left = eatingRate + 1;
            }
            else {
                if(eatingRate < closestEatingRate)
                    closestEatingRate = eatingRate;
                right = eatingRate - 1;
            }
        }

        return closestEatingRate;
    }
}
