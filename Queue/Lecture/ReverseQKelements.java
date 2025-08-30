package Queue.Lecture;

import java.util.*;

public class ReverseQKelements {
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
        Stack <Integer> st = new Stack <> ();
        while(size != k){
        st.push(q.poll());
        size++;
        }
        while(!st.isEmpty()){
        q.add(st.pop());
        }
        size = 0;
        while(size != q.size() - k){
            int x = q.poll();
            q.add(x);
            size++;
        }
        System.out.println(q);

        

    }
}
