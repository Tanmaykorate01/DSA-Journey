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
    public ListNode oddEvenList(ListNode head) 
    {
        if(head == null || head.next == null)
        {
             return head;
        }
           
        
        ListNode evenhead= head.next;
        ListNode ehead = evenhead;
        ListNode etail = evenhead;

         ListNode oddhead = head;
        ListNode ohead = oddhead;
        ListNode otail = oddhead;

       

        while(etail != null && etail.next != null)
        {
            
                otail.next =  etail.next;
                otail = otail.next;
            
            
            
                etail.next = otail.next;
                 etail = etail.next;
            
        }

        otail.next = evenhead;

        return head;
    }
}