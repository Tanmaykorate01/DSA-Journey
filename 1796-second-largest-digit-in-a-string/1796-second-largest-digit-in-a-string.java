class Solution {
    public int secondHighest(String s) 
    {
        int largest =-1;
     int secondlargest = -1;

     for(char ch : s.toCharArray())
     {
         if(Character.isDigit(ch))
         {
             int number  = (ch -'0');
             if(number > largest)
             {
                 secondlargest = largest;
                 largest = number;
             }
             else if(number < largest && number > secondlargest)
             {
                secondlargest   = number;
             }
         }
     }

     return secondlargest;
        
    }
}