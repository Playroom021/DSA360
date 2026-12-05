import java.util.PriorityQueue;

PriorityQueue<Integer> pq = new PriorityQueue<>();
// This creates a Min Heap.

// For a Max Heap, use:
PriorityQueue<Integer> pq2 =
    new PriorityQueue<>(Collections.reverseOrder());

pq.add(30);
pq.add(10);
pq.add(20);

System.out.println(pq.poll()); // 10
System.out.println(pq.poll()); // 20
System.out.println(pq.poll()); // 30

// Important PriorityQueue methods

// Method	    Purpose	            Complexity
// add(x)	    Insert element	    O(log n)
// offer(x)	    Insert element	    O(log n)
// peek()	    View minimum	    O(1)
// poll()	    Remove minimum	    O(log n)
// size()	    Number of elements	O(1)
// isEmpty()	Check empty	        O(1)