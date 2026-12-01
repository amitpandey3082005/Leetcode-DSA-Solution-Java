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
    // function to calculate the length of the linked list 
    int length(ListNode head){
        ListNode temp = head;
        int size = 0;
        while(temp != null){
            size++;
            temp = temp.next;
        }
        return size;
    }

    public ListNode rotateRight(ListNode head, int k) {
        // if list is empty or list has only one element return head
        if (head == null || head.next == null) return head;
        
        // calculate length of the linkedlist
        int len = length(head);
        
        // maintaining the k step valid when k is larger than the size of the linkedlist
        k %= len; 
        
        // if k is 0 after modulo, no rotation needed
        if (k == 0) return head;

        ListNode slow = head;
        ListNode fast = head;
        
        // move k+1 to fast pointer 
        for(int i = 1; i <= k + 1; i++){
            fast = fast.next;
        }

        while(fast != null){
            slow = slow.next;
            fast = fast.next;
        }

        ListNode newHead = slow.next;
        slow.next = null; // to avoid the loop 
        
        ListNode tail = newHead;
        while(tail.next != null){
            tail = tail.next;
        }
        tail.next = head;

        // returning the new Node 
        return newHead;
    }
}
