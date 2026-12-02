class Solution {

    /* ALGORITHM:
        -Every word will have a number (denotes hoa many chars in string) followed by #
        -To decode, whenever you read number and # (ex 4#), read x characters after.
        --Then, we either reach the end of string or another number+#
    */

    public String encode(List<String> strs) {
        String str = "";

        for(String s : strs) {
            str += s.length() + "#";
            str += s;
        }

        return str;
    }

    public List<String> decode(String str) {
        List<String> strs = new ArrayList<>();

        int i = 0;
        while(i < str.length()) {
            //Here, we are finding out how many characters are in string
            int n = 0;
            while(str.charAt(i) != '#') {
                n = n * 10 + (str.charAt(i) - '0');
                i++;
            }
            i++;

            System.out.println(n);

            //Now, we are constructing the string to add to the list
            String s = "";
            while(n > 0) {
                s += str.charAt(i);
                i++;
                n--;
            }
            strs.add(s);
            System.out.println(strs);
        }

        return strs;
    }
}
