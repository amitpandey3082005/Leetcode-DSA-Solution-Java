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
                j.next = i; // add unique element 
                j = i;      // move j to i 
            }
            i = i.next; // i will always increase to traverse 
        }
        
        j.next = null; // remove last duplicate node 
        return head;
    }
}
