class Solution {
    public boolean isAnagram(String s, String t) 
    {
        int arr[]= new int[100];

        if(s.length()!=t.length()) return false;
       
        for(int i=0;i<s.length();i++)
        {
            arr[  s.charAt(i)-'A']++;
        }

        for(int i=0;i<t.length();i++)
        {
            if(arr[t.charAt(i)-'A']==0) return false;
            else arr[t.charAt(i)-'A']--;
        }
        return true;
        
    }
}