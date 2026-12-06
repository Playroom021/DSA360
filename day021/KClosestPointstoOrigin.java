import java.util.*;

class KClosestPointstoOrigin{
    public static int [][] closestPoint(int [][] points , k){

        PriorityQueue <int[]> pq = new PriorityQueue<>( (a,b)->{
                int distA = a[0]* a[0] + b[1]* b[1];
                int distB = b[0] * b[0] + b[1] * b[1];
    
                return Integer.compare(distA, distB);
            }
        );
        
        for (int[] point : points) {
            pq.add(point);
        }

        int[][] result = new int[k][2];

        for (int i = 0; i < k; i++) {
            result[i] = pq.poll();
        }
    
    }

    
    public static void main (String [] args ){
        int[][] points = {
            {1, 3},
            {-2, 2},
            {5, 8},
            {0, 1}
        };
        
        int k = 2;
        int[][] result = closestPoint(points, 2);

        for (int[] point : result) {
            System.out.println(Arrays.toString(point));
        }
    }
}