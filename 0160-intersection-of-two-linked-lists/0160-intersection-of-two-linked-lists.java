/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution 
{
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) 
    {
            

            if(headA==null|| headB ==null)
            {
                return null;
            }
            ListNode a  = headA;
            ListNode b = headB;

            while(a !=null && b !=null)
            {
                a = a.next;
                b = b.next;
            
            }


            if(a == null)
            {
                int bextralen = 0;

                while(b != null)
                {
                    b = b.next;
                    bextralen++;
                }
                while(bextralen-->0)
                {
                    headB = headB.next;
                }
            }
            else
            {
                int aextralen = 0;

                while(a != null)
                {
                    a = a.next;
                    aextralen++;
                }

                while(aextralen-->0)
                {
                    headA = headA.next;
                }
            }



            while(headA != null && headB!=null)
            {
                if(headA != headB)
                {
                    headA = headA.next;
                    headB = headB.next;
                }
                else
                {
                    return headA;
                }
            }

            return null;


    }
}