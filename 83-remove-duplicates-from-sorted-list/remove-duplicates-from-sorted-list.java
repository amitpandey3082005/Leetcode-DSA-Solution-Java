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
    public ListNode deleteDuplicates(ListNode head) {
        if (head == null) return null;
        
        ListNode j = head; // uniqe element 
        ListNode i = head.next; // traverse list 
        
        while (i != null) {
            if (i.val != j.val) {
                j.next = i; // Naya unique node jodo
                j = i;      // j ko aage badhao
            }
            i = i.next; // i hamesha aage badhega
        }
        
        j.next = null; // Aakhiri ke duplicates hatane ke liye (e.g., 1 -> 2 -> 2)
        return head;
    }
}
