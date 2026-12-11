class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        for(int stone:stones) {
            maxHeap.offer(stone);
        }

        while(maxHeap.size()>1) {
            int c = maxHeap.poll()-maxHeap.poll();

            maxHeap.offer(c);
        }

        return maxHeap.size()>0 ? maxHeap.poll() : 0;
    }
}
