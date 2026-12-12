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
       public static ListNode reverseList(ListNode head){
        // Base case 
        if(head == null || head.next == null) return head;
        // recursive code 
        ListNode a = head.next;
        head.next = null;
        ListNode b = reverseList(a);
        a.next = head;
        return b;
    }
    public void reorderList(ListNode head) {
        if(head == null || head.next == null) return;
        // Find mid 
        ListNode slow = head;
        ListNode fast = head;
        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }
        ListNode head1 = slow.next;
        slow.next = null; // brreak the list 
        // function to reverse the linkd list 
        ListNode revHead = reverseList(head1);
        ListNode a = head;
        ListNode b = revHead;
        while(a != null && b != null){
            ListNode nextA = a.next;
            ListNode nextB = b.next; 
            a.next = b;
            b.next = nextA;
            // Move node pointer
            a = nextA;
            b = nextB;
        }
    }
}