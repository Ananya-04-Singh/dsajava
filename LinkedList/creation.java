package LinkedList;

class node {
    int data;
    node next;
    node(int data) {
        this.data = data;
    }
}

public class creation {
    public static void print(node head) {  //displaying data of LinkList
        node temp = head;
        node tail;
        while (temp.next != null) {
            temp = temp.next;
        }
        tail=temp;
        System.out.print(tail.data );
    }

    public static void main(String[] args) {
        node a = new node(10); //node creation
        node b = new node(20); //node creation
        node c = new node(30); //node creation
        node d = new node(40); //node creation
        a.next = b;  //connecting a to b
        b.next = c;  //connecting a to b
        a.next =d;  //connecting a to b
        //b.next = null;
        print(a);

    }
}