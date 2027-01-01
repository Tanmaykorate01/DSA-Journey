class Solution {
    public String removeKdigits(String num, int k) 
    {
         Deque<Character>  st = new ArrayDeque<>();

        for (char ch: num.toCharArray())
        {
            while (!st.isEmpty()&& k>0 && st.peek() >  ch)
            {
                st.pop();
                  k--;

            }

            st.push(ch);
          
        }


        while (!st.isEmpty() && k >0)
        {
            st.pop();
            k--;
        }


        StringBuilder ans = new StringBuilder();
        while (!st.isEmpty())
        {
            ans.append(st.pop());
        }

        ans.reverse();


        int index =0 ;
        while (index < ans.length() && ans.charAt(index) == '0')
        {
            ans.deleteCharAt(index);
        }


        if (ans.length() == 0)
        {
          return "0";
        }
        else {
         return ans.toString();
        }
    }
}