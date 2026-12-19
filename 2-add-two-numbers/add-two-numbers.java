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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        if(l1 == null && l2 == null) return null;
        ListNode temp1 = l1;
        ListNode temp2 = l2;
        
        int carry =0;
        int val =0;
        if(temp1 != null && temp2!= null){
            val = ((temp1.val+temp2.val) + carry)%10;
            carry = ((temp1.val+temp2.val) + carry)/10;
        }
        if(temp1 == null){
            val = (temp2.val + carry)%10;
            carry = (temp2.val + carry)/10;
        }
        if(temp2 == null){
            val = (temp1.val + carry)%10;
            carry = (temp1.val + carry)/10;
        }
        ListNode h= new ListNode(val);
        ListNode head = h;
        
        temp1 = temp1.next;
        temp2 = temp2.next;
        while (temp1 != null && temp2 != null){
            // carry += l1.value + l2.value >9? 1:0;
    
                ListNode cur = new ListNode(((temp1.val+temp2.val) + carry)%10);
                head.next = cur;
                head  = head.next;
                
                carry = ((temp1.val+temp2.val) + carry)/10;
                
                
                temp1 = temp1.next;
                temp2 = temp2.next;
        }
        while (temp2 != null){
            ListNode cur = new ListNode((temp2.val + carry)%10);
            head.next = cur;
            head  = head.next;
            carry = ((temp2.val) + carry)/10;
            temp2 = temp2.next;
        }
        while (temp1 != null){
            ListNode cur = new ListNode((temp1.val + carry)%10);
            head.next = cur;
            head  = head.next;
            carry = ((temp1.val) + carry)/10;
            temp1 = temp1.next;
        }
        while(carry != 0){
            ListNode cur = new ListNode(carry%10);
            head.next = cur;
            head  = head.next;
            carry = carry /10;

        }
        return h;
        
    }
}