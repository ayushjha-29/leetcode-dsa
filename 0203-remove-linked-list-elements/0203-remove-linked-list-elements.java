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
    public ListNode removeElements(ListNode head, int val) {
        if(head == null){
            return head;
        }

        ListNode dummy = new ListNode(0,head);
        ListNode prevNode = dummy;
        ListNode currNode = head;

        while(currNode != null){
            ListNode nextNode = currNode.next;

            if(currNode.val == val){
                prevNode.next = nextNode;
                currNode.next = null;
            }else{
                prevNode = currNode;
            }

            currNode = nextNode;
        }

        return dummy.next;
    }
}