import java.util.*;

class TopKFrequentElements {

    public static int[] topKElement(int[] nums, int k) {

        // Step 1: Count frequencies
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        // Step 2: Create Min Heap
        PriorityQueue<Map.Entry<Integer, Integer>> pq =
            new PriorityQueue<>(
                (a, b) -> a.getValue() - b.getValue()
            );

        // Step 3: Maintain only K most frequent elements
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {

            pq.add(entry);

            if (pq.size() > k) {
                pq.poll();
            }
        }

        // Step 4: Store result
        int[] result = new int[k];

        for (int i = 0; i < k; i++) {
            result[i] = pq.poll().getKey();
        }

        return result;
    }

    public static void main(String[] args) {

        int[] nums = {4, 4, 4, 5, 5, 6, 6, 6, 6, 7};
        // int[] nums = {4, 5, 5, 6, 7,7};

        int k = 2;

        int[] result = topKElement(nums, k);

        System.out.println(Arrays.toString(result));
    }
}