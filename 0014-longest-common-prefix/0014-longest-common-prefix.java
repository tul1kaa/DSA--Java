class Solution {
    public String longestCommonPrefix(String[] strs) {

        StringBuilder sb= new StringBuilder();

        //finding the length of the shortest string in the array
         int sh=strs[0].length();

        for(int i=0; i<strs.length; i++)
        {
            if( strs[i].length() < sh ) sh=strs[i].length();
        }
        
        //finding out the longest common prefix and putting it in the string builder

        for(int i=0;i< sh;i++)
        {
            for(int j=1;j<strs.length;j++)
            {
             if(strs[0].charAt(i)!=strs[j].charAt(i)) return sb.toString();
            }

            sb.append(strs[0].charAt(i));
        }
        return sb.toString();
}
}