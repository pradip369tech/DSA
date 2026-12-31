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
        if(k == 0 || head == null|| head.next == null) return head;
        ListNode leaf = head;
        int cnt = 0;
        while(leaf.next != null){
            cnt++;
            leaf = leaf.next;
        }
        cnt++;
        k = k% cnt;
        if(k == 0) return head;
        cnt = cnt - k;
        ListNode tvl = head;
        while(cnt > 1){
            cnt--;
            tvl = tvl.next;
        }
        ListNode newHead = tvl.next;
        tvl.next = null;
        leaf.next = head;
        return newHead;
    }
}