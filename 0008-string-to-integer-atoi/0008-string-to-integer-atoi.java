class Solution {
    public int myAtoi(String s) {

        s = s.trim();

        if (s.isEmpty()) return 0;

        int i = 0;

        if (s.charAt(0) == '-'||s.charAt(i)=='+') {
    
            i++;

        }

        long num = 0;

        for (; i < s.length(); i++) {

            if (s.charAt(i) < '0' || s.charAt(i) > '9') {
                break;
            }

            int digit = s.charAt(i) - '0';

            num = num * 10 + digit;

            if (num > Integer.MAX_VALUE) {
                if (s.charAt(0)=='-') return Integer.MIN_VALUE;
                else return Integer.MAX_VALUE;
            }
        }
        if(s.charAt(0)=='-')num=-num;
        return (int)num;
    }
}
