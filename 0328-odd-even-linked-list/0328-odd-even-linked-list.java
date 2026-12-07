class Solution {
    public ListNode oddEvenList(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }

        ListNode odd = head;
        ListNode even = head.next;
        ListNode evenHead = even;

        while (even != null && even.next != null) {
            // Connect odd to the next odd node
            odd.next = even.next;
            // Advance odd
            odd = odd.next;
            // Connect even to the next even node
            even.next = odd.next;
            // Advance even
            even = even.next;
        }

        // Connect the two lists
        odd.next = evenHead;

        return head;
    }
}