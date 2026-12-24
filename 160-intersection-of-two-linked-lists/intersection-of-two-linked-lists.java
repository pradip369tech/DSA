/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        
        ListNode a = headA;
        ListNode b= headB;
        int cnt1 = 0,cnt2 = 0;
        while(a!= null){
            cnt1++;
            a = a.next;
        }
        while(b != null){
            cnt2++;
            b = b.next;
        }
        int cnt = Math.abs(cnt1- cnt2);
        ListNode A = headA;

        ListNode B =  headB;
        while(cnt != 0){
            if(cnt1 > cnt2) A = A.next;
            else B = B.next;
            cnt--;
        }
        while(A!= null && B != null){
            if(A == B) return A; 
            A = A.next;
            B = B.next;
        }

        // while (a!=b){
        //     a = (a == null)? headB : a.next;
        //     b = (b == null)? headA :b.next;
            
        // }

        return null;
    }
}