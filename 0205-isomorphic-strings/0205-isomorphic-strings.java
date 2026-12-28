class Solution {
    public boolean isIsomorphic(String s, String t) {

        Map <Character, Character> hm=new HashMap<>();

        Map <Character, Character> hm1=new HashMap<>();

        if(s.length()!=t.length()) return false;

        //checking that the duplicate characters in s map to the same charecter in t
        
        for(int i=0;i<s.length();i++)
        {
            if(hm.containsKey(s.charAt(i)))
            {
                if(t.charAt(i)!=hm.get(s.charAt(i))) 
                return false;
            }
            else
            hm.put(s.charAt(i),t.charAt(i));
        }
         //checking that the duplicate characters in t map to the same charecter in s
        
         for(int i=0;i<s.length();i++)
        {
            if(hm1.containsKey(t.charAt(i)))
            {
                if(s.charAt(i)!=hm1.get(t.charAt(i))) 
                return false;
            }
            else
            hm1.put(t.charAt(i),s.charAt(i));
        }
        return true;
    }
    
}