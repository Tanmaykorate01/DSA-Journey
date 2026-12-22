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
        ListNode slow  = head;
        ListNode fast = head;


        if(head.next == null)
        {
            return head;
        }

        while(fast!=null)
        {
            fast = fast.next;
            if(fast!=null && fast.next != null)
            {
                fast = fast.next;
                slow= slow.next;

            }
        }
        return slow;
    }
    public ListNode sortList(ListNode head) 
    {
        

        if(head == null || head.next == null)
            {
                return head;
            } 
     ListNode mid = getmid(head);

     ListNode temp = head;

     while(temp!=mid)
     {
        temp = temp.next;
     }

    ListNode head2 = temp.next;
    ListNode head1 = head;
     temp.next = null;

      head1 = sortList(head1);
      head2 = sortList(head2);

     
        ListNode dummy = new ListNode(0);
        ListNode dhead = dummy;
        ListNode dtail = dummy;


        while(head1!=null && head2!=null)
        {
            if(head1.val < head2.val)
            {
                dtail.next = head1;
                head1 = head1.next;
                dtail = dtail.next;
            }
            else
            {
                 dtail.next = head2;
                head2 = head2.next;
                dtail = dtail.next;
            }
        }

        if(head1 != null)
        {
            dtail.next = head1;
        }

        
        if(head2 != null)
        {
            dtail.next = head2;
        }


        return head  = dhead.next;
       
    }
}