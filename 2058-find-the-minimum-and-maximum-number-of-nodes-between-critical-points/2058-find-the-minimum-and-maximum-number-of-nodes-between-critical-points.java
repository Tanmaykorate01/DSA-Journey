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
    public int[] nodesBetweenCriticalPoints(ListNode head) 
    {

        if(head == null)
        {
            return new int[]{-1,-1};
        }

        int pos = 1;
        List<Integer> points = new ArrayList();

        ListNode prev = head;
        ListNode curr = head.next;

        while(curr!=null && curr.next != null)
        {
            if(curr.val<prev.val && curr.val<curr.next.val)
            {
                points.add(pos);
            }
            else if(curr.val>prev.val && curr.val>curr.next.val)
            {
                points.add(pos);
            }

            pos++;
        curr = curr.next;
            prev = prev.next;
            
        }


        if(points.size()< 2)
        {
            return new int[]{-1,-1};
        }

        int mindis =Integer.MAX_VALUE;
    


        for(int i = 1;i<points.size();i++)
        {
            mindis = Math.min(mindis,points.get(i) - points.get(i-1));
        }


      int   maxdis = points.get(points.size()-1) - points.get(0);


        return new int[]{mindis,maxdis};
    }
}