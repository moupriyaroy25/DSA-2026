package queue;

import java.util.ArrayDeque;
import java.util.Queue;

public class BasicSyntax {
    static void main() {
        Queue<Integer> n = new ArrayDeque<>();
        //adding elements - add, offer
        n.add(1);
        n.add(2);
        n.add(3);
        n.offer(4);
        n.offer(5);
        System.out.println(n);
        // return the front element
        System.out.println(n.element());
        System.out.println(n.peek());
        System.out.println(n);
        // remove the front element
        System.out.println(n.poll());
        System.out.println(n.remove());
        System.out.println(n);


    }
}
