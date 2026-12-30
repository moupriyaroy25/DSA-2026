package stack;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Queue;

public class BasicSyntax {
    static void main() {
        Deque<Integer> n = new ArrayDeque<>();
        //adding elements - push
        n.push(3);
        n.push(7);
        n.push(8);
        System.out.println(n);
        n.peek();
        System.out.println(n);
        n.poll();
        System.out.println(n);
        n.pop();
        System.out.println(n);
    }
}
