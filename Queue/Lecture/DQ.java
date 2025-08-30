package Queue.Lecture;

import java.util.Deque;
import java.util.LinkedList;

public class DQ {
    public static void main(String[] args) {
        Deque <Integer> dq = new LinkedList<>();
        dq.addFirst(2);
        dq.addFirst(3);
        dq.addFirst(4);
        dq.addFirst(2);
        dq.addFirst(5);
        dq.addLast(6);
        System.out.println(dq);
        dq.pollFirst();
        dq.pollLast();
        System.out.println(dq);
        System.out.println(dq.getFirst());
        System.out.println(dq.getLast());
        dq.removeLastOccurrence(2);
        dq.removeFirstOccurrence(2);
        System.out.println(dq);
    }
}
