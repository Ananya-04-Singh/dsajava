package Queue.Lecture;
import java.util.*;
public class Basics {
    public static void main(String[] args) {
        //two ways to declare queue
        Queue <Integer> q = new ArrayDeque <> ();
        Queue <Integer> Q = new LinkedList <> ();
        q.add(10);
        q.add(2);
        q.add(3);
         q.add(4);
        System.out.println(q);
        //remove/poll() -> pop()
        q.poll();
        q.remove();
        System.out.println(q.size());
        //peek/element() -> peek()
        System.out.println(q.peek());
        System.out.println(q.element());
        System.out.println(q);

    }
}
