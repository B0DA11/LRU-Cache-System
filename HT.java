
// ___________________________ Task 7 ___________________________

public class HT {
    
    private int size ;
    private int[] keys ;
    private Node[] nodes ;
    private boolean[] occupied ;

    public HT(int size) {
        this.size = size;
        this.keys = new int [size] ;
        this.nodes = new Node [size] ;
        this.occupied = new boolean [size] ;
    }
    
    private int hashF (int key){
        return key % size ;
    }
    
    // _________________________ Task 8 ____________________________
    
    public void insert(int key, Node node) {
        int index = hashF(key);

        while (occupied[index]) {
            if (keys[index] == key) {
                nodes[index] = node;
                return;
            }
            index = (index + 1) % size;
        }

        keys[index] = key;
        nodes[index] = node;
        occupied[index] = true;
    }
    
    
    public Node search(int key) {
        int index = hashF(key);
        int start = index; 

        while (occupied[index]) {
            if (keys[index] == key) {
                return nodes[index];
            }
            index = (index + 1) % size;
            if (index == start) 
                break; 
        }
        return null ;
    }

    public void delete(int key) {
        int index = hashF(key);
        int start = index;

        while (occupied[index]) {
            if (keys[index] == key) {
                occupied[index] = false;
                nodes[index] = null;
                int next = (index + 1) % size;
            while (occupied[next]) {
                int k = keys[next];
                Node n = nodes[next];
                occupied[next] = false;
                nodes[next] = null;
                insert(k, n);
                next = (next + 1) % size;
            }
            return;
        }
        index = (index + 1) % size;
        if (index == start)
            break;
        }
    }
}
