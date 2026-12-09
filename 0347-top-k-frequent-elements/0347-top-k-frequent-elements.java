
class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> mp = new HashMap<>();

        for(int i : nums)
            mp.put(i,mp.getOrDefault(i,0)+1);

        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a,b)->a[1]-b[1]
        );

        for(int i : mp.keySet()) {
            pq.offer(new int[]{i,mp.get(i)});

            if(pq.size()>k)
                pq.poll();
        }

        int[] a = new int[k];

        for(int i=0;i<k;i++)
            a[i]=pq.poll()[0];

        return a;
    }
}
