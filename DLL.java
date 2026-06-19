
//_____________________ Task 2 ___________________

public class DLL{
    
    Node head ;
    Node tail ;

    public DLL () {
        this.head = null ;
        this.tail = null ;
    }
    
    //_____________________ Task 3 ___________________
    
    public boolean IsEmpty(){
        if(head == tail && tail == null){
            return true ;
        }
        else
            return false ;
    }
    
    public void insertAtFront(Node New){
        if(IsEmpty()){
            head = tail = New ;
        }
        else{
            New.next = head ;
            New.prev = null ;
            head.prev = New ;
            head = New ;
        }
    }
    
    //_____________________ Task 4 ___________________
    
    public void removeNode (Node node){
        if(node == null){
            System.out.println("NOde doesnot exist!");
            return;
        }
        if(head == tail && head == node){
            head = tail = null ;
        }
        else if(head == node){
            head = head.next ;
            head.prev = null ;
        }
        else if (tail == node){
            tail = tail.prev ;
            tail.next = null ;
        }
        else{
            node.prev.next = node.next ;
            node.next.prev = node.prev ;
        }
        node.next = null;
        node.prev = null;
    }
    
    //_____________________ Task 5 ___________________
    
    public void moveToFront(Node node){
        if(node == head){
            return;
        }
        removeNode(node);
        insertAtFront(node);
    }
    
    //_____________________ Task 6 ___________________
    
    public Node removeLRU(){
        if(tail == null){
            return null;
        }
        Node temp = tail ;
        removeNode(temp);
        return temp ;
    }
    
    
    
}
