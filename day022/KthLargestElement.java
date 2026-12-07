import java.util.*;

class KthLargestElement{
    public static void KthlargestEle(int [] arr ,int k){
        PriorityQueue<Integer> pq =new PriorityQueue<>( );
        for(int nums:arr){
            pq.add(nums);
            
            if(pq.size()> k){
                pq.poll();
            }
        }
        System.out.println (pq.peek());
    }
    public static void main (String [] args){
        int[] nums = {3, 2, 1, 5, 6, 4};
        int k = 2;

        KthlargestEle(nums , k);
    }
}