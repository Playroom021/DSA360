
import java.util.*;

class Node {
    int value;
    int arrayIndex;
    int elementIndex;

    Node(int value, int arrayIndex, int elementIndex) {
        this.value = value;
        this.arrayIndex = arrayIndex;
        this.elementIndex = elementIndex;
    }
}

class MergeKSortedArrays {

    public static ArrayList<Integer> merge(int[][] arr) {

        PriorityQueue<Node> pq =
            new PriorityQueue<>((a, b) -> a.value - b.value);

        for (int i = 0; i < arr.length; i++) {
            if (arr[i].length > 0) {
                pq.add(new Node(arr[i][0], i, 0));
            }
        }

        ArrayList<Integer> result = new ArrayList<>();

        while (!pq.isEmpty()) {

            Node current = pq.poll();

            result.add(current.value);

            int nextIndex = current.elementIndex + 1;

            if (nextIndex < arr[current.arrayIndex].length) {

                pq.add(new Node(
                    arr[current.arrayIndex][nextIndex],
                    current.arrayIndex,
                    nextIndex
                ));
            }
        }

        return result;
    }

    public static void main(String[] args) {

        int[][] arr = {
            {1, 4, 7},
            {2, 5, 8},
            {3, 6, 9}
        };

        System.out.println(merge(arr));
    }
}
