package LinkedList;

class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
    }
}

class SLL {
    Node head;
    Node tail;
    int size;

    void insertion(int data) {
        Node temp = new Node(data);
        if (head == null) head = tail = temp;
        else {
            tail.next = temp;
            tail = temp;
            temp.next = null;
        }
        size++;
    }

    void getSize() { // size of LinkedList
        System.out.println(size);
    }

    void print() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println(); // to move to next line after printing
    }
}

public class LengthOfLL {
    public static void main(String[] args) {
        SLL list = new SLL();
        list.insertion(10);
        list.insertion(20);
        list.insertion(30);
        list.insertion(40);
        list.print();
        list.getSize();
    }
}
