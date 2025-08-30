package Queue.Lecture;

class NodeLL {
    int data;
    NodeLL next;
    NodeLL pre;

    NodeLL(int data) {
        this.data = data;
    }
}
public class DequeLL {
    
static class DQ { // user-defined data structure
    NodeLL front;
    NodeLL rear;
    int size;

    public void addLast(int val){
        NodeLL temp = new NodeLL(val);
        if(front == null){
            front = rear = temp;
        }
        else{
            temp.pre = rear;
            rear.next = temp;
            rear = temp; 
        }
        ++size;
    }

    void addFirst(int data) {
        NodeLL temp = new NodeLL(data);
        if (front == null) front = rear = temp;
        else {
            temp.next = front;
            front.pre = temp; // important fix
            front = temp;
        }
        size++;
    }

    void pollFirst() throws Error {
        if (front == null) throw new Error("list is empty");
        if (front == rear) {
            front = rear = null;
        } else {
            front = front.next;
            front.pre = null;
        }
        size--;
    }

    void pollLast() {
        if (front == null) {
            System.out.println("list is empty");
            return;
        }
        if (front == rear) {
            front = rear = null;
        } else {
            rear = rear.pre;
            rear.next = null;
        
        size--;
        }
    }
    
    int getLast()  { // getting the value of requested index
        if (front == null) {
            System.out.println("list is empty");
            return 0;
        }
        return rear.data;
    }
   
    int getFirst()  { // getting the value of requested index
        if (front == null) {
            System.out.println("list is empty");
            return 0;
        }
        return front.data;
    }

    void getSize() { // size of LinkList
        System.out.println("size of the LinkList " + size);
    }

    void print() { // display data of LL
        NodeLL temp = front;
        while (temp != null) { // traversing the list
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
    }
}
  
    public static void main(String[] args) {
        DQ list = new DQ();
        list.addFirst(10);
        list.addFirst(5);
        list.addFirst( 30);
        list.addLast(40);
        list.print();
        System.out.println();
        list.getSize();
        System.out.println(list.getFirst());
        list.pollFirst();
        list.print();
        System.out.println();
        list.getSize();
        list.pollLast();
        list.print();
        list.getSize();
    }
}

