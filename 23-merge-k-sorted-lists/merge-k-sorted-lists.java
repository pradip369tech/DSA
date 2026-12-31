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
     public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode dummy = new ListNode(0);
        ListNode temp = dummy;
        ListNode temp1 = list1;
        ListNode temp2 = list2;
        while (temp1 != null && temp2 != null) {
            if (temp1.val <= temp2.val) {
                temp.next = temp1;   // Link the smaller node
                temp1 = temp1.next;  // Move the pointer in list1 forward
            } else {
                temp.next = temp2;   // Link the smaller node
                temp2 = temp2.next;  // Move the pointer in list2 forward
            }
            temp = temp.next;        // Move our merged list pointer forward
        }
        if (temp1 != null) {
            temp.next = temp1;
        } else if (temp2 != null) {
            temp.next = temp2;
        }
        return dummy.next;
    }
    public ListNode mergeKLists(ListNode[] lists) {
        if (lists == null || lists.length == 0) {
            return null;
        }
        int size = lists.length;
        ListNode newHead = lists[0];
        for(int i = 1 ; i < size;i++){
            newHead = mergeTwoLists(newHead,lists[i]);
        }
        return newHead;
        
    }
}