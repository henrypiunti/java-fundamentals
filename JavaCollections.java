import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

public class JavaCollections {
    public static void main(String[] args) {
        /* ###### 1. List ###### */

        // List: ordered collection that allows duplicates
        List<String> fruits = new ArrayList<>();
        fruits.add("apple");
        fruits.add("banana");
        fruits.add("cherry");
        fruits.add("apple");

        System.out.println("List: " + fruits);

        /* ###### 2. Set ###### */

        // Set: collection that does not allow duplicates
        Set<String> fruitsNotDuplicated = new HashSet<>();
        fruitsNotDuplicated.add("apple");
        fruitsNotDuplicated.add("banana");
        fruitsNotDuplicated.add("apple");

        System.out.println("Set: " + fruitsNotDuplicated);

        /* ###### 3. Map ###### */

        // Map: stores key-value pairs, keys are unique
        Map<String, String> map = new HashMap<>();
        map.put("name", "Henry");
        map.put("surname", "Piunti");

        System.out.println(map.get("name") + " " + map.get("surname"));

        /* ###### 4. Queue ###### */

        // Queue: FIFO collection (first in, first out)
        Queue<String> queue = new ArrayDeque<>();

        // offer: adds an element to the end of the queue
        queue.offer("Doc1.pdf");
        queue.offer("Doc2.pdf");

        System.out.println(queue);

        // peek: returns the first element without removing it
        System.out.println(queue.peek());

        // poll: removes and returns the first element
        queue.poll();

        System.out.println(queue);
    }
}
