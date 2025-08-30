package Queue.Lecture;

public class ArrayImplementation {
    
    public static class QueueA{
        int f = -1;
        int r = -1;
        int [] arr = new int [5];
        int size =arr.length-1;

     public void add(int data){
        if(size == r) {
            System.out.println("queue is full");
            return;
        }
        if(f == -1)   f = 0;
        arr[++r] = data;
        }

        public int poll(){
           if(f > r || f == -1) {
             System.out.println("queue is empty");
             return 0;
            }
            int x = arr[f];
            f++;
            return x;
        }

        public int peek(){
            return arr[f];
        }

        public void size(){
            System.out.println( r-f+1);
        }
        public void display(){
            if(f > r || f == -1){
                System.out.println("queue is empty..");
            }
            else{
                for(int i = f ; i <= r ; i++){
                    System.out.print(arr[i] + " ");
                }
            }
        }
    }
    public static void main(String[] args) {
      QueueA q = new QueueA();
      q.add(1);
      q.add(2);
      q.add(3);
      q.add(4);
      q.add(5);
      System.out.println(q.peek());
      q.display();
      System.out.println("removing element is " + q.poll());
      q.display();
       System.out.println("removing element is " + q.poll());
      q.display();
      System.out.println();
      q.size();
    }
}
