class MedianFinder {

    ArrayList<Integer> list;

    public MedianFinder() {
        list = new ArrayList<>();
    }
    
    public void addNum(int num) {

        // if(list.size() == 0)  {
        //     list.add(num);
        //     return;
        // }
            

        // int left = 0;
        // int right = list.size() - 1;
        // int mid = 0;
        
        // while(left < right) {
        //     mid = left + (right - left) / 2;

        //     if(list.get(mid) == num) {
        //         list.add(mid, num);
        //         return;
        //     }

        //     if(list.get(mid) < num)
        //         left = mid + 1;

        //     else
        //         right = mid - 1;
        // }

        // System.out.println(mid);
        
        // if(list.get(mid) < num)
        //     list.add(mid + 1, num);
        // else
        //     list.add(mid, num);

        int index = Collections.binarySearch(list, num);

        if(index < 0) {
            index = -index - 1;
        }

        list.add(index, num);
    }
    
    public double findMedian() {
        System.out.println(list);
        int mid = list.size() / 2;

        //If even length, find mean
        if(list.size() % 2 == 0) {
            double num = (double)(list.get(mid) + list.get(mid - 1)) / 2;
            return num;
        }

        //If odd, return middle index
        else
            return list.get(mid);
    }
}
