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
    public ListNode partition(ListNode head, int x) {
        if(head == null || head.next == null){
            return head;
        }

        ListNode smallDummy = new ListNode(0);
        ListNode largeDummy = new ListNode(0);
        ListNode smallPrev = smallDummy;
        ListNode largePrev = largeDummy;
        ListNode curr = head;

        while(curr != null){
            ListNode nextNode = curr.next;
            curr.next = null;

            if(curr.val < x){
                smallPrev.next = curr;
                smallPrev = smallPrev.next;
            }else{
                largePrev.next = curr;
                largePrev = largePrev.next;
            }
            
            curr = nextNode;
        }

        smallPrev.next = largeDummy.next;

        return smallDummy.next;
    }
}