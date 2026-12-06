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
        // 2 dummy nodes banayein
        ListNode d1 = new ListNode(-1);
        ListNode d2 = new ListNode(-1);
        
        // Tail pointers jo aage badhenge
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
        
        // Dono lists ko connect karein aur end ko null karein
        t2.next = null;       // Zaroori: Cycle avoid karne ke liye
        t1.next = d2.next;    // Choti values wali list ko badi values se jodein
        
        return d1.next;       // Original head return karein
    }
}
