class MinHeap {

    int[] heap = new int[100];
    int size = 0;

    public void insert(int value) {

        // Step 1: Insert at the end
        heap[size] = value;
        int index = size;
        size++;
    
        // Step 2: Bubble Up
        while (index > 0) {
    
            int parent = (index - 1) / 2;
    
            // Step 3: Check Min Heap property
            if (heap[index] < heap[parent]) {
    
                // Swap
                int temp = heap[index];
                heap[index] = heap[parent];
                heap[parent] = temp;
    
                // Move upward
                index = parent;
    
            } else {
                break;
            }
        }
        
    }

    public void printHeap() {
        for (int i = 0; i < size; i++) {
            System.out.print(heap[i] + " ");
        }
        System.out.println();
    }

    public static void main(String [] args ){
        MinHeap minHeap = new MinHeap();

        minHeap.insert(10);
        minHeap.insert(20);
        minHeap.insert(15);
        minHeap.insert(40);
        minHeap.insert(50);
        minHeap.insert(5);

        minHeap.printHeap();
        
    }
}