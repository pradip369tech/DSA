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
    public ListNode deleteMiddle(ListNode head) {
        if(head == null || head.next == null) return null;
        int cnt = -1;
        ListNode  tail =head, middle = head;
        while(tail != null){
            cnt ++;
            tail = tail.next;
        }
        if(cnt % 2 == 0) cnt = (cnt + 1)/2 -1;
        else cnt = cnt/2 ;
        while(cnt > 0){
            cnt--;
            middle = middle.next;
        }
        middle.next = middle.next.next;
        return head;
    }
}