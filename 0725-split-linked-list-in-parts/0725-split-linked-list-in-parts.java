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
        //first calculate the length of the  ll
        //then find out the baselrn and  if amy extra node 
        //continu the loop k times and addd teh curr in the array

ListNode []  ans = new ListNode[k];
        ListNode temp = head;
        int n = 0;

        while(temp!=null)
        {
            temp = temp.next;
            n++;
        }

        int baselen = (n / k);
        int extranode = (n % k);




        ListNode prev = null;
        ListNode curr = head ;

        for(int part = 0;part<k;part++)
        {
            if(curr ==null)
            {
                ans[part] = curr;
                continue;
            }

            ans[part] = curr;

            int width = baselen + (extranode > 0  ? 1 : 0);
            extranode--;


            for(int  i =1;i<=width;i++)
            {
                prev = curr ;
                curr = curr.next;
            }


            prev.next = null;
        }


        return ans;
    }
}