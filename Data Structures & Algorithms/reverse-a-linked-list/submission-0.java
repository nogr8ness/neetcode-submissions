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

    /*
        Strategy
        - 1 -> 2 -> 3 -> 4
        - null  1 <- 2 <- 3 <- 4
         prev  curr  next
    */

    public ListNode reverseList(ListNode head) {
        if(head == null)
            return null;

        ListNode prev = null, curr = head, next = head.next;

        while(curr != null) {
            //Change pointer to previous element
            curr.next = prev;

            //Move everything up by 1
            prev = curr;
            curr = next;
            if(next != null)
                next = next.next;
        }

        return prev;
    }
}
