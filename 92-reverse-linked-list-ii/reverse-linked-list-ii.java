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
    public ListNode reverseBetween(ListNode head, int left, int right) {
        // 1. This Approch will have O(n) Space and time Complexcity (But it can be optmized with O(1) space complexcity )
       // crete an ArrayList 
       ArrayList<ListNode> list = new ArrayList<>();
       // store element 
       ListNode temp = head;
       while(temp != null){
           list.add(temp);
           temp = temp.next;
       }
       
       int i = left-1,j=right-1;
       while(i<j){
           ListNode t1 = list.get(i);
           ListNode t2 = list.get(j);
           list.set(i,t2);
           list.set(j,t1);
           i++;j--;
       }
       
       // Now connecting the Nodes to form the linked list 
       for(i=0;i<list.size();i++){
           list.get(i).next = (i==list.size()-1) ? null : list.get(i+1);
       }
       
       // now return oth index element of the list for linkedlist 
       return list.get(0);   
    }
}