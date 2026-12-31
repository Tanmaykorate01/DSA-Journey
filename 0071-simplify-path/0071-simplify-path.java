class Solution {
    public String simplifyPath(String path) 
    {
        String parts[] = path.split("/");
        Deque<String> st= new ArrayDeque();

        for(String part :parts){
            if(part.equals("..") && !st.isEmpty())
            {
                st.pop();
            }

            if(!part.equals("") && !part.equals("..") && !part.equals("."))
            {
                st.push(part);
            }

        }

        if(st.isEmpty())
        {
            return "/";
        }

        StringBuilder ans  = new StringBuilder();
        while(!st.isEmpty())
        {
            ans.append("/");
            ans.append(st.removeLast());
        }
        
        return ans.toString();
    }
}