package LinkedList;

class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
    }
}

public class RecursivelyDisplay {

    // Iterative display method
    public static void print(Node head) {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println(); // for clean output
    }

    // Recursive display method (normal order)
    public static void recursivePrint(Node temp) {
        if (temp == null)
            return;
        System.out.print(temp.data + " ");
        recursivePrint(temp.next);
    }

    // Recursive display method (reverse order)
    public static void reverseRecursivePrint(Node temp) {
        if (temp == null)
            return;
        reverseRecursivePrint(temp.next);
        System.out.print(temp.data + " ");
    }

    public static void main(String[] args) {
        // Creating linked list: 10 -> 20 -> null
        Node a = new Node(10);
        Node b = new Node(20);
        a.next = b;

        System.out.println("Iterative display:");
        print(a);

        System.out.println("Recursive display (normal order):");
        recursivePrint(a);
        System.out.println();

        System.out.println("Recursive display (reverse order):");
        reverseRecursivePrint(a);
        System.out.println();
    }
}
