/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {
        if(head == null ) return head;
        Node tvl = head;
        Node prevN = new Node(tvl.val);
        Node newNode = prevN;
        tvl = tvl.next;
        while(tvl != null){
            Node newN = new Node(tvl.val);
            prevN.next = newN;
            prevN = prevN.next;
            tvl = tvl.next;
        }
        
        Node end = head;
        Node tvs = newNode,demo = newNode;
        // int cnt =0;
        while(end!= null){
            tvl = head;
            tvs = newNode;
            Node des = end.random;
            while(tvl != des){
                tvl = tvl.next;
                tvs = tvs.next;
                // cnt++;
            }
            demo.random = tvs;
            demo = demo.next;
            end = end.next;

        }
        return newNode;
    }
}