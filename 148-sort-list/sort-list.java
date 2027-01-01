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
    public ListNode sortList(ListNode head) {
        List <Integer> ll = new ArrayList<>();
        ListNode tvl = head,tvs = head;
        while(tvl!= null){
            ll.add(tvl.val);
            tvl = tvl.next;
        }
        ll.sort(null); //(Java 8+ approach) otherwise Collections.sort(ll);
        int idx = 0;
        while(tvs!= null){
            tvs.val = ll.get(idx++);
            tvs = tvs.next;
        }
        return head;

    }
}