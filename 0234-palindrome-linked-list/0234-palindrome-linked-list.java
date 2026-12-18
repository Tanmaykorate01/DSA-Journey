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
    public ListNode getmid(ListNode head)
    {
        ListNode slow = head;
        ListNode fast = head;

        while(fast!=null)
        {
            fast = fast.next;
            
            if(fast!=null)
            {
                fast = fast.next;
                slow = slow.next;
            }
        
        }
        return slow;
    }

    public ListNode  ReverseList(ListNode head)
    {
        ListNode prev = null;
        ListNode curr = head;

        while(curr!=null)
        {
            ListNode forward = curr.next;
            curr.next = prev;

            prev = curr;
            curr=  forward;
        }

        return prev;
    }
    public boolean isPalindrome(ListNode head) 
    {

        if(head == null)
        {
            return true;
        }

        if(head.next == null)
        {
            return true;
        }
       ListNode temp = head;
       ListNode mid  = getmid(head);


       while(temp.next != mid)
       {
        temp = temp.next;
       }
        temp.next = null;


        ListNode head2 = ReverseList(mid);

        while(head!=null && head2!=null)
        {
            if(head.val != head2.val)
            {
                return false;
            }
            else
            {
                head = head.next;
                 head2 = head2.next;
                
            }
        }

        return true;
    }
}