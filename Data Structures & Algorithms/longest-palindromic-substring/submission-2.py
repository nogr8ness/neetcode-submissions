class Solution:
    def longestPalindrome(self, s: str) -> str:
        # Brute force
        # Look at every possible substring, check if palindrome,
        #   and keep track of longest
        # O(n^3) time

        # Optimized

        if len(s) == 1:
            return s

        maxL = 0
        maxS = ""

        for i in range(len(s)):
            for j in range(i, len(s)):
                if s[i:j+1] == s[i:j+1][::-1]:
                    if len(s[i:j+1]) > maxL:
                        maxL = len(s[i:j+1])
                        maxS = s[i:j+1]
        
        return maxS