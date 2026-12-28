class Solution {
    public int romanToInt(String s) {
       int num = 0;

for (int i = 0; i < s.length(); i++)
{
    if (s.charAt(i) == 'I')
        num = num + 1;

    else if (s.charAt(i) == 'V')
        num = num + 5;

    else if (s.charAt(i) == 'X')
        num = num + 10;

    else if (s.charAt(i) == 'L')
        num = num + 50;

    else if (s.charAt(i) == 'C')
        num = num + 100;

    else if (s.charAt(i) == 'D')
        num = num + 500;

    else if (s.charAt(i) == 'M')
        num = num + 1000;

    if(i!=0){
    if (s.charAt(i) == 'V' && s.charAt(i-1) == 'I')
    {
        num = num + 3 - 5;
    }

    else if (s.charAt(i) == 'X' && s.charAt(i-1) == 'I')
    {
        num = num + 8 -10;
    }

    else if (s.charAt(i) == 'L' && s.charAt(i-1) == 'X')
    {
        num = num + 30 - 50;
    }

    else if (s.charAt(i) == 'C' && s.charAt(i-1) == 'X')
    {
        num = num + 80-100;
    }

    else if (s.charAt(i) == 'D' && s.charAt(i-1) == 'C')
    {
        num = num + 300-500;
    }

    else if (s.charAt(i) == 'M' && s.charAt(i-1) == 'C')
    {
        num = num + 800-1000;
    }
    }
}
  return num;  }
}