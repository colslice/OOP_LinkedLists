package assignment3;

// Main Class File: LinkedListTester
// File: Node
// Class: COP 3330 - Section 2
// Name: Colin Hopkins
// Date: July 27, 2024


public class Node {

    private int item;
    private Node next;


    public Node(int item){
        this.item = item;
        next = null;
    }


    public void setNext (Node n){
        next = n;
    }


    public Node getNext(){
        return next;
    }


    public int getItem(){
        return item;
    }


    public String toString(){
        return "Node item is: " + item;
    }
}
