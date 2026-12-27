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

    public ListNode getmid(ListNode head)
    {
        ListNode slow = head;
        ListNode fast = head;

        while(fast!=null)
        {
            fast  = fast.next;
            if(fast!=null)
            {
                fast= fast.next;
                slow = slow.next;
            }
        }
        return slow;
    }
    public ListNode deleteMiddle(ListNode head) 
    {

        if(head.next == null)
        {
            return null;
        }
        ListNode temp = head;
        ListNode mid  = getmid(head);

        while(temp != null)
        {
            if(temp.next == mid)
            {
                temp.next = temp.next.next;
            }

            temp = temp.next;
        }


        return head;
    }
}