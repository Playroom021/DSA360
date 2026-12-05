

class HeepDeletion{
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

    public int extractMin() {

    if (size == 0) {
        throw new IllegalStateException("Heap is empty");
    }

    int min = heap[0];

    heap[0] = heap[size - 1];
    size--;

    int index = 0;

    while (true) {

        int leftChild = 2 * index + 1;
        int rightChild = 2 * index + 2;

        int smallest = index;

        if (leftChild < size &&
            heap[leftChild] < heap[smallest]) {

            smallest = leftChild;
        }

        if (rightChild < size &&
            heap[rightChild] < heap[smallest]) {

            smallest = rightChild;
        }

        if (smallest == index) {
            break;
        }

        int temp = heap[index];
        heap[index] = heap[smallest];
        heap[smallest] = temp;

        index = smallest;
    }

    return min;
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