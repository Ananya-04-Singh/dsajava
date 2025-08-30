package Queue.Lecture;
public class CircularQA {
     static class CQA{
        int front = -1;
        int rear = -1;
        int size = 0;
        int [] arr = new int[100];

         void add(int data){
            if(size == arr.length) {
                System.out.println("queue is full..");
                return ;
            }
            if(size == 0) {
                front = rear = 0;
                arr[rear] = data;
                size++;
            }
            else if(rear == arr.length-1 && size < arr.length) {
                rear = 0;
                arr[rear] = data;
                size++;
            }
            else {
                arr[++rear] = data;
                size++;
            }
        }

        int remove() {
            if(size == 0) {
                System.out.println("queue is empty..");
                return 0;
            }
            else {
                int x = arr[front];
                if(front == arr.length-1)  front = 0;
                else front++;
                size--;
                return x;
            }
        }
         int peek() {
            if(size == 0) {
                System.out.println("queue is empty..");
                return 0;
            }
            else return arr[front];
        }
         void display() {
            System.out.print("queue have..");
            if(size == 0) {
                System.out.println("queue is empty..");
            }
            else if(front <= rear){
              for(int i = front ; i <= rear ; i++){
                 System.out.print(arr[i] + " ");
                }
            }
            else if(front > rear){
                for(int i = front ; i < arr.length ; i++){
                 System.out.print(arr[i] + " ");
                }
                for(int i = 0 ; i <= rear ; i++){
                    System.out.print(arr[i] + " ");
                }
                
            }
            System.out.println();
        }
            
    }
 public static void main(String[] args) {
     CQA q = new CQA();
     q.add(2);
     q.add(3);
     q.add(4);
     q.add(5);
     q.add(6);
     q.display();
     System.out.println( "removing element "+ q.remove());
     System.out.println( "removing element "+ q.remove());
     System.out.println( "removing element "+ q.remove());
     System.out.println(q.peek());
     q.add(8);
     q.display();

    }    
}
