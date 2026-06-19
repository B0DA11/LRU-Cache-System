
public class LRU {
    
    private DLL list;
    private HT table;
    private int capacity;
    private int currentSize;

    public LRU(int capacity) {
        this.capacity = capacity;
        this.list = new DLL();
        this.table = new HT(capacity);
        this.currentSize = 0;
    }

    public int get(int key) {
        Node node = table.search(key);
        if(node == null)
            return -1 ;
        list.moveToFront(node);
        return node.value;
    }

    public void put(int key, int value) {
        Node node = table.search(key);
        if(node != null) {
            node.value = value;
            list.moveToFront(node);
        } else {
            if(capacity == currentSize){
                Node D = list.removeLRU();
                table.delete(D.key);
                currentSize -- ;
            }
            Node New = new Node(key, value);
            list.insertAtFront(New);
            table.insert(key, New);
            currentSize++;
        }
    }
    
    public void remove(int key) {
    Node node = table.search(key);
    if (node == null)
        return;
    list.removeNode(node);
    table.delete(key);
    currentSize--;
    }
    
    public void display() {
    Node curr = list.head;
    while (curr != null) {
        System.out.print("[Key:" + curr.key + " Value:" + curr.value + "]");
        if (curr.next != null)
            System.out.print(" -> ");
        curr = curr.next;
    }
    }
    
}

