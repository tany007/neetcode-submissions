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
    public void reorderList(ListNode head) {
        if(head==null || head.next==null) {
            return;
        }

        ListNode slow = head;
        ListNode fast = head;

        while(fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

         ListNode second = slow.next;
         slow.next = null;

        // Merge the two halves
        ListNode first = head;
        second = reverse(second);
        merge(first, second);
    }

    private ListNode reverse(ListNode node){
        if(node==null || node.next==null)
            return node;
        ListNode rest_node = reverse(node.next);
        ListNode rest_tail = node.next;
        rest_tail.next = node;
        node.next = null;
        return rest_node;
    }

    private ListNode merge(ListNode first, ListNode second) {
        while (second != null) {
            // Store next pointers before we break the chain
            ListNode firstNext = first.next;
            ListNode secondNext = second.next;

            // Insert the second node after the first node
            first.next = second;
            second.next = firstNext;

            // Move both pointers forward
            first = firstNext;
            second = secondNext;
        }
        return first;
    }
}
