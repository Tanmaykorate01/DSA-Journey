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
class Solution 
{
    public ListNode reverseKGroup(ListNode head, int k)
     {
        ListNode temp = head;

        int  n = 0;

        while(temp!=null)
        {
            n++;
            temp = temp.next;
        }



        if( n < k)
        {
            return head;
        }


        ListNode prev = null;
        ListNode curr  = head;


        for(int  i=1;i<=k;i++)
        {
            ListNode forward = curr.next;
            curr.next = prev ;
            prev = curr ;
            curr=forward;
        }

             ListNode reverseans  = reverseKGroup( curr ,k);
             head.next = reverseans;

             return prev;


    }
}