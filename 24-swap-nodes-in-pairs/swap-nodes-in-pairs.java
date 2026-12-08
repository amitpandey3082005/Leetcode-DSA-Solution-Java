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
    public ListNode swapPairs(ListNode head) {
        if (head == null || head.next == null) return head; // To manage list for empty list or single node list

        ListNode dummy = new ListNode(-1);
        ListNode c = dummy;
        ListNode a = head;
        ListNode b = head.next;

        while (b != null) {
            c.next = b;
            a.next = b.next;
            b.next = a;

            // moving the Node pointer
            c = a;
            a = a.next;
            b = (a != null) ? a.next : null; // Manage null pointer exception 
        }
        return dummy.next;
    }
}
