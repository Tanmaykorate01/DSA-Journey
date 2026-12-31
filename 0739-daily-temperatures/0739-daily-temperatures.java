class Solution {
    public int[] dailyTemperatures(int[] temperatures) 
    {
        int answer[] =  new int[temperatures.length];

        Deque<Integer> st = new ArrayDeque();

        for(int i =0;i<temperatures.length;i++)
        {
            while(!st.isEmpty() && temperatures[i] > temperatures[st.peek()])
            {
                int prev = st.pop();
                int ans=  i - prev;
                answer[prev] = ans
;            }
st.push(i);
        }

        return answer;
        
    }
}