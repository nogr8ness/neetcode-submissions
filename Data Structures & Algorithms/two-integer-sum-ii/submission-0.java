class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int[] solution = new int[2];

        for(int i = 0; i < numbers.length; i++) {
            for(int j = i + 1; j < numbers.length; j++) {
                if(numbers[i] + numbers[j] == target) {
                    solution[0] = i+1;
                    solution[1] = j+1;

                    return solution;
                }

            }
        }

        return solution;
    }
}
