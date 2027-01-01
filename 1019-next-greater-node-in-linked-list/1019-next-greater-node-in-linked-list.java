/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public int[] nextLargerNodes(ListNode head) 
    {
       //step 1 : convert the ll into the arraylist cuase we have to store the index to acess it using the stack 

       List  <Integer> list = new ArrayList();
       ListNode temp = head;
       Deque<Integer> st = new ArrayDeque();
       while(temp != null)
       {
        list.add(temp.val);
        temp = temp.next;
       }   

       int ans[] = new int[list.size()];

       for(int  i =0;i<list.size();i++)
       {
        while(!st.isEmpty() && list.get(i) > list.get(st.peek()))
        {
            int index = st.pop();
            ans[index] = list.get(i);

        }
        st.push(i);
       }


       return ans;
    }
}