class Solution
 {
    public String decodeString(String s) 
    {
        Stack<Integer> numbertrack = new Stack();
        Stack<StringBuilder> stringtrack = new Stack();
        int number  = 0;
        StringBuilder curr = new StringBuilder();

        for(char ch : s.toCharArray())
        {
            if(Character.isDigit(ch))
            {
                number = number  * 10 +(ch - '0');
            }
            else if(ch == '[')
            {
               
                numbertrack.push(number);
                stringtrack.push(curr);

                 number =0 ;
                curr = new StringBuilder();

            }
            else if(ch == ']')
            {
               int  repeatnumber = numbertrack.pop();
              StringBuilder  prev = stringtrack.pop();

                for(int i =1;i<=repeatnumber;i++)
                {
                    prev.append(curr);
                }

                curr= prev;
            }
            else
            {
              curr.append(ch);
            }
        }
        return  curr.toString();
    }
}