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
    public ListNode oddEvenList(ListNode head) {
        // अगर 0 या 1 नोड है, तो कुछ करने की ज़रूरत नहीं
        if (head == null || head.next == null) return head;

        ListNode odd = head;         // for odd node 
        ListNode even = head.next;   // for even node 
        ListNode evenHead = even;    // prserve list of even 

        // traversing to the linkedlist 
        while (even != null && even.next != null) {
            odd.next = even.next;    // simply add even.next will always be odd 
            odd = odd.next;          // Now move odd pointer 

            even.next = odd.next;    // simply add even.next to the odd next 
            even = even.next;        // Now Move even pointer 
        }

        //Add odd list with even list 
        odd.next = evenHead;
        return head;
    }
}
