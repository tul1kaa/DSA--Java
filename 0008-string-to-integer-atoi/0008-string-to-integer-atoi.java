class Solution {
    public int myAtoi(String s) {

        s = s.trim();

        if (s.isEmpty()) return 0;

        int sign = 1;
        int i = 0;

        if (s.charAt(0) == '-') {
            sign = -1;
            i++;
        }
        else if (s.charAt(0) == '+') {
            i++;
        }

        long num = 0;

        for (; i < s.length(); i++) {

            if (!Character.isDigit(s.charAt(i))) {
                break;
            }

            int digit = s.charAt(i) - '0';

            num = num * 10 + digit;

            if (num > Integer.MAX_VALUE) {
                if (sign == 1) return Integer.MAX_VALUE;
                else return Integer.MIN_VALUE;
            }
        }

        return (int)(num * sign);
    }
}
