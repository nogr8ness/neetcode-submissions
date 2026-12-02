public class KthLargest {

    int k = 0;
    List<int> nums;

    public KthLargest(int k, int[] nums) {
        this.k = k;
        this.nums = new List<int>(nums);
        this.nums.Sort();
    }
    
    public int Add(int val) {
        int index = nums.BinarySearch(val);
        if (index < 0) index = ~index;
        nums.Insert(index, val);

        //Finds kth largest element
        return nums[nums.Count-k];
    }
}
