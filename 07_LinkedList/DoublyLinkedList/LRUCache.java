
import java.util.HashMap;

// Design a data structure that follows the constraints of a Least Recently Used (LRU) cache.

// Implement the LRUCache class:

// LRUCache(int capacity) Initialize the LRU cache with positive size capacity.
// int get(int key) Return the value of the key if the key exists, otherwise return -1.
// void put(int key, int value) Update the value of the key if the key exists. Otherwise, add the key-value pair to the cache. If the number of keys exceeds the capacity from this operation, evict the least recently used key.
// The functions get and put must each run in O(1) average time complexity.

class Node{
    int key;
    int val;

    Node prev;
    Node next;

    Node(int key,int val){
        this.key = key;
        this.val = val;
    }
}
public class LRUCache {
    private int capacity;
    private HashMap<Integer,Node> map = new HashMap<>();

    private Node head;
    private Node tail;

    public LRUCache(int capacity) {

        this.capacity = capacity;
        head = new Node(-1,-1);
        tail = new Node(-1,-1);

        head.next = tail;
        tail.prev = head;
    }

    private void DeleteNode(Node node){
        Node previous = node.prev;
        Node nextNode = node.next;

        previous.next = nextNode;
        nextNode.prev = previous;
    }

    private void insertAfterHead(Node node){
        Node nxtNode = head.next;

        node.next = nxtNode;
        node.prev = head;

        head.next = node;
        nxtNode.prev = node;
    }

    private Node removeLRU(){
        Node lru = tail.prev;


        DeleteNode(lru);

        return lru;
    }
    
    public int get(int key) {
        
        if(!map.containsKey(key)){
            return -1;
        }

        Node node = map.get(key);

        DeleteNode(node);
        insertAfterHead(node);

        return node.val;
    }
    
    public void put(int key, int value) {
        
        if(map.containsKey(key)){

            Node node = map.get(key);
            node.val = value;

            DeleteNode(node);
            insertAfterHead(node);

            return;
        }

        if(map.size() == capacity){
            Node lru = removeLRU();

            map.remove(lru.key);
        }

        Node newNode = new Node(key,value);

        map.put(key,newNode);

        insertAfterHead(newNode);
    }

    public static void main(String[] args) {
        
        LRUCache lruCache = new LRUCache(2);

        lruCache.put(1,1);
        lruCache.put(2,2);

        System.out.println(lruCache.get(1));

        lruCache.put(3,3);

        System.out.println(lruCache.get(2));

        lruCache.put(4,4);

        System.out.println(lruCache.get(1));
        System.out.println(lruCache.get(3));
        System.out.println(lruCache.get(4));
    }
}
