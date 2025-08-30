package LinkedList;

class Node {
    int data;
    Node next;
    Node pre;

    Node(int data) {
        this.data = data;
    }
}

class DLL { // user-defined data structure
    Node head;
    Node tail;
    int size;

    void insertionAtEnd(int data) { // insertion at tail
        Node temp = new Node(data);
        if (head == null) head = tail = temp;
        else {
            tail.next = temp;
            temp.pre = tail;
            tail = temp;
            tail.next = null;
        }
        size++;
    }

    void insertionAtFront(int data) {
        Node temp = new Node(data);
        if (head == null) head = tail = temp;
        else {
            temp.next = head;
            head.pre = temp; // important fix
            head = temp;
        }
        size++;
    }

    void insertionAtPosition(int idx, int data) {
        if (idx < 1 || idx > size + 1) {
            System.out.println("error invalid position");
            return;
        }
        if (idx == 1) {
            insertionAtFront(data);
            return;
        }
        if (idx == size + 1) {
            insertionAtEnd(data);
            return;
        }

        Node temp = new Node(data);
        Node x = head;
        for (int i = 1; i < idx - 1; i++) {
            x = x.next;
        }
        temp.next = x.next;
        temp.pre = x;
        x.next.pre = temp; // fix
        x.next = temp;
        size++;
    }

    void deletionAtFront() throws Error {
        if (head == null) throw new Error("list is empty");
        if (head == tail) {
            head = tail = null;
        } else {
            head = head.next;
            head.pre = null;
        }
        size--;
    }

    void deletionAtPosition(int idx) throws Error {
        if (idx < 1 || idx > size) throw new Error("invalid index");
        if (idx == 1) {
            deletionAtFront();
            return;
        }
        Node temp = head;
        for (int i = 1; i < idx - 1; i++) {
            temp = temp.next;
        }
        Node toDelete = temp.next;
        temp.next = toDelete.next;
        if (toDelete.next != null) {
            toDelete.next.pre = temp;
        } else {
            tail = temp; // deleted last node
        }
        size--;
    }

    int get(int idx) throws Error { // getting the value of requested index
        if (idx == size) return tail.data;
        if (idx > size || idx < 1) throw new Error("error");
        Node temp = head;
        for (int i = 1; i < idx; i++) { // searching the index
            temp = temp.next;
        }
        return temp.data;
    }

    void set(int idx, int data) throws Error { // replacing the value at requested index
        if (idx == size)
            tail.data = data;
        if (idx > size || idx < 1) throw new Error("error");
        Node temp = head;
        for (int i = 1; i < idx; i++) { // searching the index
            temp = temp.next;
        }
        temp.data = data;
    }

    void getSize() { // size of LinkList
        System.out.println("size of the LinkList " + size);
    }

    void print() { // display data of LL
        Node temp = head;
        while (temp != null) { // traversing the list
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
    }
}

public class DoublyLL {
    public static void main(String[] args) {
        DLL list = new DLL();
        list.insertionAtEnd(10);
        list.insertionAtFront(20);
        list.insertionAtPosition(1, 30);
        list.insertionAtPosition(2, 40);
        list.print();
        System.out.println();
        list.getSize();
        System.out.println(list.get(3));
        list.set(4, 50);
        list.print();
        list.getSize();
        System.out.println();
        list.deletionAtFront();
        list.print();
        list.getSize();
        System.out.println();
        list.deletionAtPosition(3);
        list.print();
        list.getSize();
    }
}
