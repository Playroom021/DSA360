

import java.util.*;

class DeleteMinHeap {

    static void heapify(int[] arr, int n, int i) {

        int smallest = i;

        int left = 2 * i + 1;
        int right = 2 * i + 2;

        // Your logic here
        
        if (left < n && arr[left] < arr[smallest]) {
            smallest = left;
        }
        
        if (right < n && arr[right] < arr[smallest]) {
            smallest = right;
        }
        
        if(smallest != i){
            int temp = arr[i];
            arr[i]=arr[smallest];
            arr[smallest]=temp;
            heapify(arr,n,smallest);
        }

    }

    static int deleteMin(int[] arr, int n) {
    
        if (n == 0) {
            throw new IllegalStateException("Heap is empty");
        }
    
        int root = arr[0];
    
        arr[0] = arr[n - 1];
    
        n--;
    
        heapify(arr, n, 0);
    
        return root;
    } 
    
    static void buildHeap(int[] arr) {

        int n = arr.length;

        for (int i = (n / 2) - 1; i >= 0; i--) {

            heapify(arr, n, i);

        }
    }
    public static void main (String [] args ){
        int[] arr = {40, 20, 30, 10, 15, 5, 25};
        int n = arr.length;
        
        buildHeap(arr);
        deleteMin(arr,n);
        for(int i=0; i<n ; i++){
            System.out.println (arr[i]);
            // System.out.println (/ \);
            
        }
    }
}
