/*
// Definition for a Node.
class Node {
    public int val;
    public List<Node> neighbors;
    public Node() {
        val = 0;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val) {
        val = _val;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val, ArrayList<Node> _neighbors) {
        val = _val;
        neighbors = _neighbors;
    }
}
*/

class Solution {
    public Node cloneGraph(Node node) {
        // use a Map<Node> to put in all the cloned node so we won't copy more
        Map<Node, Node> map = new HashMap<>();
        return dfs(node, map);
    }
    public Node dfs(Node node, Map<Node, Node> map){
        if(node == null) return null;
        if (map.containsKey(node)) {
            return map.get(node);
        }
        Node newNode = new Node(node.val);
        // Save before visiting neighbors
        map.put(node, newNode);
        for(Node neighbor: node.neighbors){
            newNode.neighbors.add(dfs(neighbor, map));
        }
        return newNode;
    }
}