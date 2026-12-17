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
    public ListNode middleNode(ListNode head) 
    {
        ListNode temp = head;

        int len= 0;

        while(temp !=null)
        {
            len++;
            temp = temp.next;
        }

        int pos = len / 2;

        ListNode pro = head;
        int i =0;
        while(i!=pos)
        {
            i++;

            pro = pro.next;

        }

           return pro;


    }
}