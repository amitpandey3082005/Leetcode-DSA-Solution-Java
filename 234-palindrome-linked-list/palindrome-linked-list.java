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
    public boolean isPalindrome(ListNode head) {
        // creating an Array list 
        ArrayList<Integer> arr = new ArrayList<>();
        ListNode temp = head;

        while(temp !=null){
            arr.add(temp.val); // store arraylist value 
            // moving temp node pointer 
            temp = temp.next;
        }
        // Now logic to check palindrome 
        int i=0,j=arr.size()-1;
        while(i<j){
            if( ! arr.get(i).equals(arr.get(j))) return false;
            i++;j--;
        }
        return true;
    }
}