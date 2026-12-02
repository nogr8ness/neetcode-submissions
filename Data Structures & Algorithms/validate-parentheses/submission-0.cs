public class Solution {
    public bool IsValid(string s) {
        //Store all open brackets
        List<char> par = new List<char>();

        foreach(char c in s) {
            //If open bracket, add to list
            if(IsOpen(c)) {
                par.Add(c);
            }

            

            //If closed bracket, check if last element of list is open
            if(IsClosed(c)) {
                if(par.Count == 0) return false;

                //If equal, remove element from list
                if(isPair(par[par.Count-1], c)) par.RemoveAt(par.Count-1);
                else return false;
            }

        }


        //If list is empty by this point, return true
        //else, return false
        return par.Count == 0;
    }

    //Checks if character is open bracket
    public bool IsOpen(char c) {
        return c == 40 || c == 91 || c == 123;
    }

    //checks if character is closed bracket
    public bool IsClosed(char c) {
        return c == 41 || c == 93 || c == 125;
    }

    //Checks if brackets match
    public bool isPair(char c1, char c2) {
        
        return (c1 == 40 && c2 == 41) || 
                (c1 == 91 && c2 == 93) ||
                (c1 == 123 && c2 == 125);
    }
}
