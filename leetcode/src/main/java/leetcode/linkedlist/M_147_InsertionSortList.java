package leetcode.linkedlist;

public class M_147_InsertionSortList {

    /**
     Idea: Since we have to modify the list, including its head -> use dummy start node to avoid keeping track of list's head
     Also, maintain a pointer to the last node of the sorted segment
     Traverse each node in the unsorted segment, find the correct position in the sorted segment to insert and perform insertion.
     ---
     TC: O(N^2)
     SC: O(1)
     */
    public ListNode insertionSortList(ListNode head) {
        ListNode dummy = new ListNode(1 << 30);
        dummy.next = head;

        ListNode prevSortedNode = head;
        ListNode curNode = head.next;

        while (curNode != null) {
            // check if curNode is already been sorted
            if (curNode.val >= prevSortedNode.val) {
                prevSortedNode = curNode;
                curNode = curNode.next;
                continue;
            }

            // find correct insertion position
            ListNode temp = dummy;
            while (temp.next.val < curNode.val) {
                temp = temp.next;
            }

            // insert
            prevSortedNode.next = curNode.next;
            curNode.next = temp.next;
            temp.next = curNode;
            curNode = prevSortedNode.next;
        }

        return dummy.next;
    }
}
