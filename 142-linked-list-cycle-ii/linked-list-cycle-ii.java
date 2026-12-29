/**
 * Definition for singly-linked list.
 * class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public ListNode detectCycle(ListNode head) {
        HashSet <ListNode> hm = new HashSet<>();
        ListNode travel = head;
        while(travel != null){
            
            if(hm.contains(travel)){
                break;
            }
            hm.add(travel);
            travel = travel.next;
        }
        return travel;

        
    }
}