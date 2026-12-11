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
        if(head==null) {
            return null;
        }

        Map<Node, Node> map = new HashMap<>();
        for(Node cur = head; cur != null; cur = cur.next) {
            Node copy = map.computeIfAbsent(cur, k -> new Node(k.val));
            if(cur.next != null) {
                copy.next = map.computeIfAbsent(cur.next, k -> new Node(k.val));
            }
            if(cur.random != null) {
                copy.random = map.computeIfAbsent(cur.random, k -> new Node(k.val));
            }
        }
        return map.get(head);
    }
}
