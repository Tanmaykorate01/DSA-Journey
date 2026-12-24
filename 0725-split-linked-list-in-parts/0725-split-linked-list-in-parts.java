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
    public ListNode[] splitListToParts(ListNode head, int k) 
    {

        int  n =0;
        ListNode temp = head;
        ListNode ans[] = new ListNode[k];

        while(temp!=null)
        {
            n++;
            temp = temp.next;
        }

        int baselen = (n / k);
        int extranode = (n % k);

        ListNode prev = null;
        ListNode curr = head;

        for(int part = 0;part<k;part++)
        {


            if(curr  == null)
            {
                ans[part] = null;
                continue;
            }
                ans[part] = curr;


                int width = baselen + (extranode > 0 ? 1 : 0);
                extranode--;

                for(int i=0;i<width;i++)
                {
                    prev = curr;
                    curr = curr.next;
                }

                prev.next = null;
        }
        
        return ans;
    }
}