/**
 * Definition for singly-linked list.
 * class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public boolean hasCycle(ListNode head)
     {
        HashSet<ListNode> set= new HashSet();


        ListNode temp = head;
        if(head == null)
        {
            return false;
        }

        if(head.next==null)
        {
            return false;
        }

        while(temp!=null)
        {
            if(!set.contains(temp))
            {
                set.add(temp);
                temp = temp.next;
            }
            else
            {
                return true;
            }
        }

        return false;
    }
}