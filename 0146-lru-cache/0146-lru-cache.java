class LRUCache {
    // key value pairs with a fixed size - map
    // get put is O(1) in map
    // but we have to maintain an order for these key value pairs
    // what else is O(1) to update? LinkedList
    // when we get, we put the node to the begining of the list
    // when we put, 
    //     1) if it exists: we delete the old node, and put it at the begining of the list
    //     2) if it doesn't exist && the number is not too big, we put it at the begining of the list
    //     3) if it doesn't exist,  if the number of keys is too big, we delete the last node, and put it at the begining of the list
    // how to manipulate end and start, use double linkedList
    // put key, value pair in each node
    class Node {
        int key;
        int value;
        Node next;
        Node prev;
        public Node(int key, int value){
            this.key = key;
            this.value = value;
        }
    }
    Map<Integer, Node> map = new HashMap<>();
    Node head = new Node(0, 0);
    Node tail = new Node(0, 0);
    int capacity;
    public LRUCache(int capacity) {
        this. capacity = capacity;
        head.next = tail;
        tail.prev = head;
    }
    
    public int get(int key) {
        // exist, get node by key;
        if(map.containsKey(key)){
            Node node = map.get(key);
            // put node to the beginning - delete the node
            delete(key, node.value);
            // put node to the beginning - to the beginning
            addFirst(key, node.value);
            return node.value;
        }
        // not exist
        return -1;
    }
    
    public void put(int key, int value) {
    // when we put, 
    //     1) if it exists: we delete the old node, and put it at the begining of the list
    //     2) if it doesn't exist && the number is not too big, we put it at the begining of the list
    //     3) if it doesn't exist,  if the number of keys is too big, we delete the last node, and put it at the begining of the list
        if(map.containsKey(key)){
            delete(key, value);
            addFirst(key, value);
        } else{
            if(map.size() >= capacity){
                delete(tail.prev.key, tail.prev.value);
            }
            addFirst(key, value);
        }
    }
 
    public void addFirst(int key, int value){
        // add to list
        Node node = new Node(key, value);
        node.next = head.next;
        node.prev = head;
        head.next.prev = node;
        head.next = node;
        map.put(key, node);
    }
    public void delete(int key, int value){
        Node node = map.get(key);
        // delete from list
        node.prev.next = node.next;
        node.next.prev = node.prev;
        map.remove(key);
    }
}

/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */