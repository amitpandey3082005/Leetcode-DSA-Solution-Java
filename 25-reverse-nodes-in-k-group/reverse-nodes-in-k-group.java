class Solution {
    public static ListNode reverse(ListNode head) {
        ListNode prev = null;
        ListNode fr = null;
        ListNode curr = head;

        while (curr != null) {
            fr = curr.next;
            curr.next = prev;
            prev = curr;
            curr = fr;
        }
        return prev;
    }

    public ListNode reverseKGroup(ListNode head, int k) {
        if (head == null || k == 1) return head;

        ListNode dummy = new ListNode(-1);
        dummy.next = head;
        ListNode prevTail = dummy;

        while (head != null) {
            ListNode temp = head;

            // 1. Move temp to the k-th node (becomes null if fewer than k nodes remain)
            for (int i = 0; i < k - 1 && temp != null; i++) {
                temp = temp.next;
            }

            // 2. If fewer than k nodes remain, attach as-is and stop
            if (temp == null) {
                prevTail.next = head;
                break;
            }

            // 3. Mark start of next group and cut current group
            ListNode head2 = temp.next;
            temp.next = null;

            // 4. Reverse current group and attach to prevTail
            prevTail.next = reverse(head);

            // 5. Update pointers for next iteration
            prevTail = head;
            head = head2;
        }

        return dummy.next;
    }
}
