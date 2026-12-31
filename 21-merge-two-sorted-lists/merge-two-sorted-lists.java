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
        // 1. Create a dummy node to act as the starting anchor of our merged list
        ListNode dummy = new ListNode(0);
        ListNode temp = dummy; // This pointer will move as we build the list
        
        ListNode temp1 = list1;
        ListNode temp2 = list2;
        
        // 2. Loop as long as BOTH lists have nodes to compare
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
        
        // 3. If there are remaining nodes in either list, append them
        if (temp1 != null) {
            temp.next = temp1;
        } else if (temp2 != null) {
            temp.next = temp2;
        }
        
        // 4. Return the head of the merged list (which is right after our dummy)
        return dummy.next;
    }
}