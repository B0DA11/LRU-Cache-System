/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Marwan
 */
//_____________________ Task 1___________________

public class Node {
    
    int key ;
    int value ;
    Node next ; 
    Node prev ;

    public Node(int key, int value) {
        this.key = key;
        this.value = value;
        this.next = null ;
        this.prev = null ;
    }
}