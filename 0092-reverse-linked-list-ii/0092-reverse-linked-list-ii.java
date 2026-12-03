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
        if(head == null || head.next == null){
            return head;
        }

        ListNode dummy = new ListNode(0,head);
        ListNode prevLeft = dummy;

        for(int i = 1 ; i < left ; i++){
            prevLeft = prevLeft.next;
        }

        ListNode leftNode = prevLeft.next;

        ListNode prevNode = prevLeft;
        ListNode currNode = leftNode;

        for(int i=1 ; i <= right - left + 1 ; i++){
            ListNode nextNode = currNode.next;

            currNode.next = prevNode;
            prevNode = currNode;
            currNode = nextNode;
        }

        prevLeft.next = prevNode;
        leftNode.next = currNode;

        return dummy.next;
    }
}