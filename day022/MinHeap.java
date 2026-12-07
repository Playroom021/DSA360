import java.util.*;

class MinHeap {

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

    static void buildHeap(int[] arr) {

        int n = arr.length;

        for (int i = (n / 2) - 1; i >= 0; i--) {

            heapify(arr, n, i);

        }
    }
    public static void main (String [] args ){
        int[] arr = {40, 20, 30, 10, 15, 5, 25};
        buildHeap(arr);
        for(int nums : arr){
            System.out.println (nums);
            // System.out.println (/ \);
            
        }
    }
}