
import java.util.HashMap;

// Design a data structure that follows the constraints of a Least Recently Used (LRU) cache.

// Implement the LRUCache class:

// LRUCache(int capacity) Initialize the LRU cache with positive size capacity.
// int get(int key) Return the value of the key if the key exists, otherwise return -1.
// void put(int key, int value) Update the value of the key if the key exists. Otherwise, add the key-value pair to the cache. If the number of keys exceeds the capacity from this operation, evict the least recently used key.
// The functions get and put must each run in O(1) average time complexity.

// Platform : Leetcode
// Level : Hard
// Time Complexity : O(1), Space Complexity : O(n)

class Node{
    int key;
    int val;
    int freq;

    Node prev;
    Node next;

    Node(int key,int val){
        this.key = key;
        this.val = val;
        this.freq = 1;
    }
}
class DoublyLinkedList{

    Node head;
    Node tail;
    int size;

    DoublyLinkedList(){
        head = new Node(-1,-1);
        tail = new Node(-1,-1);

        head.next = tail;
        tail.prev = head;

        size = 0;
    }

    void insertAfterHead(Node node){

        Node nxtNode = head.next;

        node.next = nxtNode;
        node.prev = head;

        head.next = node;
        nxtNode.prev = node;

        size++;
    }

    void remove(Node node){

        Node previous = node.prev;
        Node nextNode = node.next;

        previous.next = nextNode;
        nextNode.prev = previous;

        size--;
    }

    Node DeleteLastNode(){
        
        if(size == 0){
            return null;
        }

        Node lru = tail.prev;

        remove(lru);

        return lru;
    }

    boolean isEmpty(){
        return size == 0;
    }
}
public class LFUCache {
    private int capacity;
    private int minFreq;
    private HashMap<Integer,DoublyLinkedList> freqList;
    private HashMap<Integer,Node> keyToNode;

    public LFUCache(int capacity) {

        this.capacity = capacity;
        this.minFreq = 0;

        freqList = new HashMap<>();
        keyToNode = new HashMap<>();
    }

    private void updateFreq(Node node){

        int oldFreq = node.freq;

        DoublyLinkedList oldList = freqList.get(oldFreq);

        oldList.remove(node);

        if(oldFreq == minFreq && oldList.isEmpty()){
            minFreq++;
        }

        node.freq++;

        DoublyLinkedList newList = 
            freqList.computeIfAbsent(
                node.freq,
                k -> new DoublyLinkedList()
            );
        
        newList.insertAfterHead(node);
    }
    
    public int get(int key) {
        
        if(!keyToNode.containsKey(key)){
            return -1;
        }

        Node node = keyToNode.get(key);

        updateFreq(node);

        return node.val;
    }
    
    public void put(int key, int value) {
        
        if(capacity == 0){
            return;
        }

        if(keyToNode.containsKey(key)){

            Node node = keyToNode.get(key);

            node.val = value;

            updateFreq(node);

            return;
        }

        if(keyToNode.size() == capacity){

            DoublyLinkedList minList =
                freqList.get(minFreq);

            Node lfu = minList.DeleteLastNode();

            keyToNode.remove(lfu.key);
        }

        Node newNode = new Node(key,value);

        keyToNode.put(key,newNode);

        DoublyLinkedList list = 
            freqList.computeIfAbsent(
                1,
                k -> new DoublyLinkedList()
            );
        
        list.insertAfterHead(newNode);

        minFreq = 1;
    }

    public static void main(String[] args) {
        
        LFUCache lfu = new LFUCache(2);

        lfu.put(1,1);
        lfu.put(2,2);
        System.out.println(lfu.get(1));
        lfu.put(3,3);
        System.out.println(lfu.get(2));
        System.out.println(lfu.get(3));
        lfu.put(4,4);
        System.out.println(lfu.get(1));
        System.out.println(lfu.get(3));
        System.out.println(lfu.get(4));
    }
}
