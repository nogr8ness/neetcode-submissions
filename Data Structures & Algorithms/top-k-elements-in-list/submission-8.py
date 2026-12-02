class Solution:
    def topKFrequent(self, nums: List[int], k: int) -> List[int]:
        # Store key-value pairs in a dict
        # key: the number
        # value: frequency

        # Sort keys of dict, and return according to k

        freq = {}

        for num in nums:
            if num in freq:
                freq[num] += 1
            else:
                freq[num] = 1

        # Make a list of [frequency, number]s

        arr = []
        for num, count in freq.items():
            arr.append([count, num])
        arr.sort()

        ans = []
        while len(ans) < k:
            ans.append(arr.pop()[1])
        return ans
        