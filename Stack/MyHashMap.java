public class MyHashMap {
    static class Node {
        int key, value;
        Node next;
        Node(int key, int value) { this.key = key; this.value = value; }
    }

    private Node[] buckets = new Node[10];

    private int index(int key) {
        return Math.floorMod(key, buckets.length);
    }

    void put(int key, int value) {
        int i = index(key);
        Node current = buckets[i];
        while (current != null) {
            if (current.key == key) {
                current.value = value;
                return;
            }
            current = current.next;
        }
        Node node = new Node(key, value);
        node.next = buckets[i];
        buckets[i] = node;
    }

    int get(int key) {
        Node current = buckets[index(key)];
        while (current != null) {
            if (current.key == key) return current.value;
            current = current.next;
        }
        return -1;
    }

    void remove(int key) {
        int i = index(key);
        Node current = buckets[i], previous = null;
        while (current != null) {
            if (current.key == key) {
                if (previous == null) buckets[i] = current.next;
                else previous.next = current.next;
                return;
            }
            previous = current;
            current = current.next;
        }
    }

    public static void main(String[] args) {
        MyHashMap map = new MyHashMap();
        map.put(1, 100);
        map.put(11, 200);
        System.out.println(map.get(1));
        System.out.println(map.get(11));
        map.put(1, 150);
        System.out.println(map.get(1));
        map.remove(11);
        System.out.println(map.get(11));
    }
}
