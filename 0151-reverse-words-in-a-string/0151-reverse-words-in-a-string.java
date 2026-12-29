
class Solution {
    public String reverseWords(String s) {

        StringBuilder sb = new StringBuilder();
        StringBuilder word = new StringBuilder();

        for (int i = s.length() - 1; i >= 0; i--) {

            if (s.charAt(i) != ' ') {
                word.append(s.charAt(i));
            }
            else if (word.length() > 0) {

                if (sb.length() > 0) {
                    sb.append(' ');
                }

                sb.append(word.reverse());
                word.setLength(0);
            }
        }

        // Process the first word
        if (word.length() > 0) {
            if (sb.length() > 0) {
                sb.append(' ');
            }
            sb.append(word.reverse());
        }

        return sb.toString();
    }
}