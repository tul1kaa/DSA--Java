

class Solution {
    public String reverseWords(String s) {

        s = s.trim();
        s = s + ' ';

        char arr[] = new char[s.length()];

        int p = arr.length - 1;
        String word = "";

        for (int i = 0; i < s.length(); i++) {

            if (s.charAt(i) != ' ') {
                word = word + s.charAt(i);
            } 
            else {

                if (!word.isEmpty()) {

                    for (int j = word.length() - 1; j >= 0; j--) {
                        arr[p] = word.charAt(j);
                        p--;
                    }

                    arr[p] = ' ';
                    p--;

                    word = "";
                }
            }
        }

        String st = String.valueOf(arr);
        st = st.trim();

        return st;
    }
}
