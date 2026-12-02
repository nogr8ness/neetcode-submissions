class Solution:
    def groupAnagrams(self, strs: List[str]) -> List[List[str]]:
        # Store in a dict
        # key: word
        # value: all of its anagrams (including the word itself)

        # Check for anagram: sorted(a) == sorted(b)

        words = {}

        for s in strs:
            if tuple(sorted(s)) in words:
                words[tuple(sorted(s))].append(s)
            else:
                words[tuple(sorted(s))] = [s]

        # Output
        return list(words.values())