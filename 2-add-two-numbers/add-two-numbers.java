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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode dummy = new ListNode(-1);
        ListNode t = dummy;
        ListNode t1 = l1;
        ListNode t2 = l2;
        int carry = 0;

        while (t1 != null || t2 != null || carry != 0) {
            int sum = carry;
            if (t1 != null) {
                sum += t1.val;
                t1 = t1.next;
            }
            if (t2 != null) {
                sum += t2.val;
                t2 = t2.next;
            }

            if (sum > 9) {
                t.next = new ListNode(sum % 10);
                carry = 1;
            } else {
                t.next = new ListNode(sum);
                carry = 0;
            }
            t = t.next;
        }

        return dummy.next;
    }
}
