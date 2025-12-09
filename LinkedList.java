package assignment3;

// Main Class File: LinkedListTester
// File: LinkedList
// Class: COP 3330 - Section 2
//
// Name: Colin Hopkins
// Date: July 27, 2024


public class LinkedList {

    private Node head;

    public LinkedList() {
        head = null;
    }

    public void addTail(int item) {
        Node newNode = new Node(item);
        if (isEmpty())
            head = newNode;
        else {
            Node cur = head;
            while (cur.getNext() != null) {
                cur = cur.getNext();
            }
            cur.setNext(newNode);
        }
    }

    public void deleteTail() {
        if (head == null || head.getNext() == null) {
            head = null;
        } else {
            Node current = head;
            while (current.getNext().getNext() != null) {
                current = current.getNext();
            }
            current.setNext(null);
        }

    }

    public void remove(Node node) {
        if (!isEmpty()) {
            if (head == node) {
                head = head.getNext();
            } else {
                Node cur = head;
                while (cur.getNext() != null && cur.getNext() != node) {
                    cur = cur.getNext();
                }
                if (cur.getNext() == null) {
                    System.out.println("No element");
                } else {
                    cur.setNext(cur.getNext().getNext());
                }
            }
        } else {
            System.out.println("Empty list. Nothing to remove");
        }
    }

    public void addAfter(Node node, int item) {
        if (node != null) {
            Node n = new Node(item);
            n.setNext(node.getNext());
            node.setNext(n);
        } else {
            System.out.println("Linked list is empty or node not found");
        }
    }


    public boolean isEmpty() {
        return head == null;
    }


    public void shrink() {
        int current, previous;
        int count = -100;

        Node cur = head;
        while (cur != null && cur.getNext() != null) {
            current = cur.getNext().getItem();
            previous = cur.getItem();
            if (previous > 0) {
                int result = previous * 2 + 7;
                if (result == current) {
                    addAfter(cur.getNext(), count);
                    count++;
                    Node nextNode = cur.getNext().getNext();
                    remove(cur.getNext());
                    remove(cur);
                    cur = nextNode;
                } else {
                    cur = cur.getNext();
                }
            } else {
                cur = cur.getNext();
            }
        } // end of while

        // We add the count variable to the end of the list
        addAfter(cur, count);
        cur = head;
        while (cur.getNext().getNext() != null){
            cur = cur.getNext();
        }
        // If there is already a negative number at the end of the list, we can delete the tail
        if (cur.getItem() < 0 && cur.getNext().getItem() < 0){
            deleteTail();
        }
    }

    /**
     * This method utilizes StringBuilder to convert the linked list into a String.
     *
     */
    public String toString(){
        StringBuilder listString = new StringBuilder();
        Node cur = head;
        int index = 1;
        while (cur != null){
            // No leading space needed for the beginning of the String
            if (index == 1){
                listString.append(cur.getItem());
            } else {
                String current = " " + cur.getItem();
                listString.append(current);
            }
            index++;
            cur = cur.getNext();
        }
        return listString.toString();
    }

}
