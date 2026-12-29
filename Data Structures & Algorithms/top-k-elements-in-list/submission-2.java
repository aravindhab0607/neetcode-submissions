class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> count = new HashMap<>();

        for( int num : nums ){
            count.merge(num, 1, Integer::sum);
        }

        PriorityQueue<int[]> queue = new PriorityQueue<>( (a, b) -> Integer.compare( a[0], b[0] ) );

        for (Map.Entry<Integer, Integer> entry : count.entrySet()) {
            queue.offer( new int[] {entry.getValue(), entry.getKey() } );
            if( queue.size() > k ){
                queue.poll();
            }
        }

        int[] output = new int[k];
        for( int i = 0; i < k ; i++  ){
            output[i] = queue.poll()[1];
        }

        return output;
    }
}
