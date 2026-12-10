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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        // edge case 
        if(list1 == null && list2 == null) return list1;
        ListNode temp1 = list1;
        ListNode temp2 = list2;
        ListNode dummy = new ListNode(-1);
        ListNode k = dummy;
        while(temp1 != null && temp2 != null){
            if(temp1.val <temp2.val){
                  k.next = temp1;
                  temp1 = temp1.next;
            }else{
                k.next = temp2;
                temp2 = temp2.next;
            }

            k = k.next;
        }
        // when list1 has more node than list2
        if(temp1 != null){
            k.next = temp1;
        } 
        // when list2 has more node than list 1
        if(temp2 != null){
            k.next = temp2;
        }

        return dummy.next;
    }
}