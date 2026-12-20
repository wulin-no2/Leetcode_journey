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
        if(head == null) return null;
        // if no random, easy to copy
        // but for random, we need to find the copied node.random to point, how to get it?
        // we need a way to find it based on the origical node, map
        Map<Node, Node> map = new HashMap<>();
        Node p1 = head;
        Node dummyHead = new Node(0);
        Node p2 = dummyHead;
        while(p1 != null){
            Node node = new Node(p1.val);
            node.next = p1.next;
            map.put(p1, node);
            p2.next = node;
            p2 = node;
            p1 = p1.next;
        }
        // got copy list dummyHead.next;
        // now copy random
        p1 = head;
        p2 = dummyHead.next;
        while(p1 != null){
            Node curr = p2;
            curr.random = map.get(p1.random);
            p1 = p1.next;
            p2 = p2.next;
        }
        return dummyHead.next;
        
    }
}