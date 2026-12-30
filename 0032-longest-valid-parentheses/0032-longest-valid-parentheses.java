class Solution 
{
    public int longestValidParentheses(String s) 
    {
        int max = 0;

        Deque<Integer> st  = new ArrayDeque();
        st.push(-1);

        for(int i=0;i<s.length();i++)
        {
            char ch = s.charAt(i);
            if(ch =='(')
            {
                st.push(i);
            }
            else
            {
                st.pop();
                if(st.isEmpty())
                {
                    st.push(i);
                }
                else
                {
                    int current = i - st.peek();
                    max = Math.max(current,max);
                }
            }
        }

        return max;
    }
}