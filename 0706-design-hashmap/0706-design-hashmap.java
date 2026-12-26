class MyHashMap {
    private static class Node {
        int key;
        int val;
        Node next;

        private Node (int key, int val) {
            this.key = key;
            this.val = val;
        }
    }
    private static final int CAPACITY =1001;
    private Node[] buckets;

    public MyHashMap() {
        this.buckets = new Node[CAPACITY];
    }
    
    public void put(int key, int value) {
        int idx = key % CAPACITY;
        Node cur = buckets[idx];
        while(cur != null) {
            if (cur.key == key) {
                cur.val = value;
                return;
            }
            cur = cur.next;

        }
        Node head = new Node(key, value);
        head.next = this.buckets[idx];
        this.buckets[idx] = head;
        
    }
    
    public int get(int key) {
        int idx = key % CAPACITY;
        Node head = buckets[idx];
        while (head != null) {
            if (key == head.key) {
                return head.val;
            }
            head = head.next;
        }
        return -1;
    }
    
    public void remove(int key) {
        int idx = key % CAPACITY;
        Node head = buckets[idx];
        if (head == null) {
            return;
        }

        if (key == head.key) {
            buckets[idx] = head.next;
            return;
        }
        Node prev = null;

        while (head != null && head.key != key) {
            prev = head;
            head = head.next;
        }

        if (head != null && head.key == key) {
            prev.next = head.next;
        }
    
    }
}

/**
 * Your MyHashMap object will be instantiated and called as such:
 * MyHashMap obj = new MyHashMap();
 * obj.put(key,value);
 * int param_2 = obj.get(key);
 * obj.remove(key);
 */