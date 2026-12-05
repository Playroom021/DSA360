import java.util.*;

class KthLargestElement{

    public static int kthlargeEle(int[] nums , int k){
        PriorityQueue<Integer> pq =
            new PriorityQueue<>( );

        for(int num : nums){          
            pq.add(num);
            
            if(sp.size()>=k){
                pq.poll();
            }
        }
        return pq.peek();
    }
    public static void main (String [] args){
        
        int[] nums = {7, 10, 4, 3, 20, 15};
        

        int result=kthlargeEle(nums,2);
        System.out.println (result);
        
    }
}

