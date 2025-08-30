package LinkedList;
class node {
    int data;
    node next;
    node(int data) {
        this.data = data;
    }
}
class SLL{   //user defined data structure
    node head;
    node tail;
     int size;
    void insertionAtEnd(int data){  //insertion at tail
        node temp = new node(data);
        if(head == null) head = tail = temp;
        else{
            tail.next = temp;
            tail = temp;
            temp.next = null;
        }
        size++;
    }
    void insertionAtFront(int data){  //insertion at front
        node temp = new node(data);
        if(head == null) head = tail = temp;
        else{
            temp.next = head;
           head = temp;
        }
        size++;
    }
    void insertionAtPosition(int idx,int data){  //insertion at position
        node temp = new node(data);
        if(idx==1) {
            insertionAtFront(data);
            return;
        }
        if(idx==size+1) {
            insertionAtEnd(data);
            return;
        }
        if(idx>size || idx<0) {
            System.out.println("error invalid position");
            return ;
        }   //insertion
             node x=head;
            for(int i=1;i<idx-1;i++){
               x=x.next;
            }
            temp.next = x.next;
           x.next = temp;
           size++;
    }
    void deletionAtFront() throws Error{  //deletion from front
        if(head == null) throw new Error("list is empty");
        head = head.next;
        size--;
    }
    void deletionAtPosition(int idx) throws Error{  //deletion at requested position
        if(idx == 1){
            deletionAtFront();
            return;
        }
        if(idx > size || idx < 1) throw new Error("error");
        node temp = head;
        for(int i=1;i<idx-1;i++){  //searching the index
         temp = temp.next;
        } //deletion
        if(temp.next == tail) tail = temp;
        temp.next = temp.next.next;
        size--;
    }
    int get(int idx) throws Error{  //getting the value of requested index
    if(idx == size) return tail.data;
    if(idx > size || idx < 1) throw new Error("error");
    node temp = head;
    for(int i=1;i<idx;i++){  //searching the index
        temp = temp.next;
    }
    return temp.data;
   }
    void set(int idx,int data) throws Error{  //replacing the value at requested index
        if(idx == size)          tail.data = data;
        if(idx > size || idx < 1)  throw new Error("error");
        node temp =head;
        for(int i=1;i<idx;i++){  //searching the index
            temp = temp.next;
        }
        temp.data = data;
   }
    void getSize(){  //size of LinkList
        System.out.println("size of the LinkList "+ size);
    }
    void print() {   //display data of LL
        node temp = head;
        while (temp != null) {  //traversing the list
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
    }
}
public class Insertion {
    public static void main(String[] args) {
        SLL list = new SLL();
        list.insertionAtEnd(10);
        list.insertionAtFront(20);
        list.insertionAtPosition(1,30);
        list.insertionAtPosition(2,40);
        list.print();
        System.out.println();
        list.getSize();
        System.out.println(list.get(3));
        list.set(4,50);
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
