class Solution {
    public int strStr(String haystack, String needle) {
        if(haystack.length()<needle.length()) return -1;
        for (int i = 0; i < haystack.length(); i++) {
            int k=i;
            for (int j = 0; j < needle.length(); j++) {
                if(k>haystack.length()-1) break;
                if (haystack.charAt(k) == needle.charAt(j))
                  {

                    
                    k++;

                    if (j == needle.length() - 1) {
                        return i;
                    }
                }

                else {
                    break;
                }
            }
        }

        return -1;
    }
}