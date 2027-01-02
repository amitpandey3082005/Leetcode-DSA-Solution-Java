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
    // function to reverse a singly linkedlist 
    public static ListNode reverse(ListNode head){
        ListNode prev = null;
        ListNode curr = head;
        ListNode fr = null;

        while(curr != null){
            fr = curr.next;
            curr.next = prev;
            prev = curr;
            curr = fr;
        }
        return prev;
    }
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
         ListNode head1 = reverse(l1);
        ListNode head2 = reverse(l2);
        // create dummy node 
        ListNode dummy = new ListNode(-1);
        ListNode t = dummy;
        ListNode t1 = head1;
        ListNode t2 = head2;
        int carry=0;
        while(t1 != null || t2 != null || carry !=0){
            int sum = carry;
            if(t1 != null){
                sum += t1.val;
                t1 = t1.next;
            }
            if(t2 != null){
                sum += t2.val;
                t2 = t2.next;
            }
            // ensure to store digit not cnumbers 
            if(sum>9){
                t.next = new ListNode(sum%10);
                carry = 1;
            }else{
                t.next = new ListNode(sum);
                carry = 0;
            }
            t = t.next; 
        }
        // Reverse the result back to forward order
        ListNode res = reverse(dummy.next);

        // Skip leading zeros if present (e.g., 0 -> 0 -> 5 becomes 5)
        while (res != null && res.val == 0 && res.next != null) {
            res = res.next;
        }
        return res;
    }
}