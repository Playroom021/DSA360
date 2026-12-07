import java.util.*;

class KthSmallestEle{
    public static void KthSmallestEle(int [] arr ,int k){
        PriorityQueue<Integer> pq =new PriorityQueue<>(Collections.reverseOrder());
        for(int nums:arr){
            pq.add(nums);
            
            if(pq.size()> k){
                pq.poll();
            }
        }
        System.out.println (pq.peek());
    }
    public static void main (String [] args){
        int[] nums = {7, 10, 4, 3, 20, 15};
        int k = 3;

        KthSmallestEle(nums , k);
    }
}