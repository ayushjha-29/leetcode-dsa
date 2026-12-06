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
    public ListNode[] splitListToParts(ListNode head, int k) {
        int size = 0;
        ListNode currNode = head;

        while(currNode != null){
            size++;
            currNode = currNode.next;
        }

        int baseSize = size / k;
        int extra = size % k;

        ListNode [] result = new ListNode[k];
        currNode = head;

        for(int i = 0 ; i < k ; i++){
            int partSize = baseSize + (i < extra ? 1 : 0);

            if(partSize == 0){
                result[i] = null;
                continue;
            }

            result[i] = currNode;

            for(int j = 1 ; j < partSize ; j++){
                currNode = currNode.next;
            }

            ListNode nextNode = currNode.next;
            currNode.next = null;
            currNode = nextNode;
        }

        return result;
    }
}