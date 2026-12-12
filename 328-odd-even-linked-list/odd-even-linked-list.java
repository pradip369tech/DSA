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
    public ListNode oddEvenList(ListNode head) {
        
        ListNode temp = head;
        if(head == null) return null;
        if(head.next == null) return head;
        if(head.next.next == null) return head;
        
        ListNode odd = new ListNode(temp.val);
        temp = temp.next;
        ListNode even = new ListNode(temp.val);
        ListNode f = odd;
        ListNode e = even;
        temp = temp.next;
        int count = 0;
        while(temp != null){
            if(count% 2 == 0){
                ListNode front = new ListNode(temp.val);
                odd.next = front;
                odd = odd.next ;
            }
            else if(count% 2 != 0){
                ListNode back = new ListNode(temp.val);
                even.next = back;
                even = even.next ;
            }
            count++;
            temp = temp.next;
        }
        ListNode t = f;

        while(t.next != null){
            t = t.next;
        }
        t.next = e;
        return f;
    }
}