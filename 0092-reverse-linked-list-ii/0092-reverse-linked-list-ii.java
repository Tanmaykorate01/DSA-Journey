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
    public ListNode reverseBetween(ListNode head, int left, int right) 
    {

        ListNode dummy = new ListNode(0);
        dummy.next = head;
      

        ListNode before  =  null;
        ListNode start = null;
        ListNode after  = null;


        ListNode temp = dummy;
        int pos = 1;
        while(pos <=left-1)
        {
            temp = temp.next;
            pos++;
        }

        before = temp ;
        start  = temp.next;
        

        temp = head;

        int poss = 1;

        while(poss < right)
        {
            temp = temp.next;
            poss++;
        }

        after = temp.next;




        ListNode prev  = before;
        ListNode curr= start;

        while(left <= right)
        {
            ListNode forward = curr.next;
            curr.next = prev;
            prev = curr;
            curr = forward;
            left++;
        }



        before.next = prev ;
        
        start.next  = after;


        return  dummy.next;
    }
}