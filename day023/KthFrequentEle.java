import java.util.*;

class KthFrequentEle{
    public sytatic int [] solution(int [] nums ,int k ){
        HashMap<Integer,Integer> map =  new HashMap<>();

        for(int num : nums){
            map.put(num,map.getOrDefault(num,0)+1);    
        }

        PriorityQueue <map.Entry<Integer,Integer>> pq = new PriorityQueue<> ((a,b)-> a.getValue() - b.getValue());

        for(map.Entry<Integer,Integer> entry: map.everySet() ){
            pq.add(entry);

            if(pq.size()>k){
                pq.poll();
            }
        }

        int[] result = new int[k];

        for (int i = 0; i < k; i++) {
            result[i] = pq.poll().getKey();
        }

        return result;
    }
}