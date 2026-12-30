class Solution {
    public String simplifyPath(String path)
     {

        Deque<String> st = new ArrayDeque();
        String parts[] = path.split("/");

        for(String part  : parts)
        {
            if(part.equals("..") && !st.isEmpty())
            {
                st.pop();

            }

            if(!part.equals(".")&& !part.equals("") && !part.equals(".."))
            st.push(part);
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