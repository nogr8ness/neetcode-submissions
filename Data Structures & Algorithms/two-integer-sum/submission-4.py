class Solution:
    def twoSum(self, nums: List[int], target: int) -> List[int]:
        # Store all nums in a dict [number: index]
        # Lookup the complement for every num

        numDict = dict()
        for i in range(len(nums)):
            
            complement = target - nums[i]

            if complement in numDict and numDict[complement] != i:
                return [numDict[complement], i]

            numDict[nums[i]] = i
        
        return [-1]