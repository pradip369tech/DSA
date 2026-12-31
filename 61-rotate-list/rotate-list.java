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
    public ListNode rotateRight(ListNode head, int k) {
        if(k == 0 || head == null|| head.next == null) return head; // single element check or not
        ListNode leaf = head;
        int cnt = 0;
        while(leaf.next != null){
            cnt++;
            leaf = leaf.next;
        }
        cnt++;
        k = k% cnt;    // rotate again brings the list like k is multiple of length of list
        if(k == 0) return head;
        cnt = cnt - k;
        ListNode tvl = head;
        while(cnt > 1){     // why > 1 as what to reach element just before need to brake
            cnt--;
            tvl = tvl.next;   
        }
        ListNode newHead = tvl.next;
        tvl.next = null;
        leaf.next = head;
        return newHead;
    }
}