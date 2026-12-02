public class Solution {
    public bool IsAnagram(string s, string t) {
        List<char> chars = new List<char>();

        foreach(char c in s) {
            chars.Add(c);
        }

        foreach(char c in t) {
            if(!chars.Contains(c))
                return false;
            chars.Remove(c);
        }

        if(chars.Count > 0)
            return false;

        return true;
    }
}
