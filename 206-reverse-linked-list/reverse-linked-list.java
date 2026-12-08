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
    public ListNode reverseList(ListNode head) {

       // Itetrative method -- to reverse the linked list 
        ListNode prev = null;
        ListNode fr = null;
        ListNode curr = head;

        while(curr != null){
            fr = curr.next;
            curr.next = prev;
            prev = curr;
            curr = fr;
        }

        return prev;
    }
}