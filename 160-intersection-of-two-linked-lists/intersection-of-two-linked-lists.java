/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public ListNode getIntersectionNode(ListNode head1, ListNode head2) {
       int len1=0;
       ListNode temp1 = head1;
       while(temp1!=null){
        len1++;
        temp1 = temp1.next;
       }   
       int len2=0;
       ListNode temp2 = head2;
       while(temp2 !=null){
        len2++;
        temp2 = temp2.next;
       }
       temp1 = head1;temp2 = head2;
       if(len1>len2){
         int diff = len1-len2;
         for(int i=0;i<diff;i++){
            temp1 = temp1.next;
         }
       }else {
        int diff = len2-len1;
        for(int i=0;i<diff;i++){
            temp2 = temp2.next;
        }
       }

       while(temp1 !=temp2){
        temp1 = temp1.next;
        temp2 = temp2.next;
       }
       return temp1;
    } 
}