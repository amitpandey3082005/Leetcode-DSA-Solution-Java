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
    public ListNode partition(ListNode head, int x) {
        // crete two dummy node 
        ListNode d1 = new ListNode(-1);
        ListNode d2 = new ListNode(-1);
        
        // creting tail for traversing 
        ListNode t1 = d1;
        ListNode t2 = d2;
        
        ListNode temp = head;

        while (temp != null) {
            if (temp.val < x) {
                t1.next = temp;
                t1 = t1.next;
            } else {
                t2.next = temp;
                t2 = t2.next;
            }
            temp = temp.next;
        }
        
        // connect list 
        t2.next = null;       // avoid cycle
        t1.next = d2.next;    // Connect list 
        
        return d1.next;       // return head
    }
}
