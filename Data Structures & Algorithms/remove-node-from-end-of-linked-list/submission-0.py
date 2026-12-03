# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next

class Solution:
    def removeNthFromEnd(self, head: Optional[ListNode], n: int) -> Optional[ListNode]:
        """
        Brute force
        -Loop to end of list, find length
        -[1, 2, 3, 4], n = 2
        -length = 4
        -start from head, find 3rd element (index: length - n)

        Remove the element
        -prev, curr
        -prev.next = curr.next

        Edge cases
        -1 element -> return None
        -Remove head -> change the head, return that
        """

        if head.next is None:
            return head.next # return empty element

        # Find length [1, 2, 3]
        curr = head
        cnt = 0
        while curr is not None:
            cnt += 1
            curr = curr.next
        
        # Remove element
        num = cnt - n
        if num == 0:
            head = head.next
            return head

        prev = head
        curr = head.next

        # [1, 2, 3], n = 2

        for i in range(1, num):
            prev = curr
            curr = curr.next
        
        prev.next = curr.next
        return head