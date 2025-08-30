package Queue.Assignments;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class RemoveLastKElements {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Queue<Integer> q = new LinkedList<>();
        q.add(3);
        q.add(4);
        q.add(5);
        q.add(6);
        q.add(7);
        q.add(8);
        System.out.println("how many elements are to be remove..?");
        int k = sc.nextInt();
        int size = 0;
        
        int n = q.size();
        if(k <= n){ 
          Queue <Integer> h = new LinkedList <> ();
          while(size < n-k){
             h.add(q.poll());
             size++;
            }
           while(!q.isEmpty()){
             q.poll();
            }
           while(!h.isEmpty()){
              q.add(h.poll());
            }
       }
       else System.out.println("not possible..");
        System.out.println(q);


    }
}
