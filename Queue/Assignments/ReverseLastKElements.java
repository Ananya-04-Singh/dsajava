package Queue.Assignments;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class ReverseLastKElements {
    static void reverse(Queue <Integer> q,int k){
        int temp;
        if(q.isEmpty()) return;
        if(k == 0)  return ;
        else {
            temp = q.remove();
            reverse(q,k-1);
            q.add(temp);
        }
    }
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
         Queue<Integer> q = new LinkedList<>();
        q.add(3);
        q.add(4);
        q.add(5);
        q.add(6);
        q.add(7);
        System.out.println("how many elements are to be reverse..?");
        int k = sc.nextInt();
        int size = 0;
        int n = q.size();

        while(size < n-k){
         q.add(q.poll());
         size++;
        }
        reverse(q,k);
        System.out.println(q);
    }
}
