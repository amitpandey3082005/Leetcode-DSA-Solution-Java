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
    // function to return the reverse of the list 
    public static ListNode reverse(ListNode head){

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

    public int pairSum(ListNode head) {
        // traverse linkedlist 
        // ListNode temp = head;
        // int count = 0;
        // while(temp != null){
        //     count++;
        //     temp = temp.next;
        // }
        // int n = count/2;
        // temp = head; // moving temp to the head of linked list  
        // for(int i=0;i<n-1;i++){
        //     temp = temp.next;
        // }
    ListNode slow = head;
    ListNode fast = head.next.next;

    while (fast != null && fast.next != null) {
        slow = slow.next;
         fast = fast.next.next;
    }

      ListNode head2 = slow.next; 
      slow.next = null;           

         
        ListNode newHead2 = reverse(head2); 
        ListNode temp1 = head;
        ListNode temp2 = newHead2; 
        
        int currSum = 0, twinSum = 0; 
        while (temp1 != null) {
            currSum = temp1.val + temp2.val;
            twinSum = Math.max(twinSum, currSum); 
            temp1 = temp1.next;
            temp2 = temp2.next;
        }

        return twinSum;
    }
}
