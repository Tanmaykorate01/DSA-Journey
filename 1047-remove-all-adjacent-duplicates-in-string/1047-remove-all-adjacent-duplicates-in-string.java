class Solution {
    public String removeDuplicates(String s) {
        
        Stack<Character>  st = new Stack();

        for( char ch : s.toCharArray())
        {
            if(st.isEmpty())
            {
                st.push(ch);
            }
            else
            {
                if(ch == st.peek())
                {
                    st.pop(); 
                }
                else
                {
                    st.push(ch);
                }
            }
        }
        if(st.isEmpty())
        {
            return "";
        }
        else
        {
            StringBuilder ans = new StringBuilder();

            while(!st.isEmpty())
            {
                ans.append(st.peek());
                st.pop();
            }

            return ans.reverse().toString();
        }
    }
}