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
    public ListNode mergeInBetween(ListNode list1, int a, int b, ListNode list2) 
    {
        ListNode tempa = list1;

        for(int i =1;i<a;i++)
        {
            tempa = tempa.next;
        }
   

        ListNode tempb = list1;

        for(int i =0;i<b;i++)
        {
                tempb = tempb.next;
        }

        tempa.next = list2;
        while(tempa.next != null)
        {
            tempa = tempa.next;
        }

        tempa.next = tempb.next;

        return list1;



    }
}