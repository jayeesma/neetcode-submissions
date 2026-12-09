class KthLargest {
    PriorityQueue<Integer> queue = new PriorityQueue();
    int k;

    public KthLargest(int k, int[] nums) {
        this.k = k;
        for (int num : nums) {
            if (!queue.isEmpty() && queue.size() == k) {
                if (queue.peek() < num) {
                    queue.poll();
                    queue.offer(num);
                }
            } else {
                queue.offer(num);
            }
        }
    }

    public int add(int val) {
        if (!queue.isEmpty() && queue.size() == k) {
            if (queue.peek() < val) {
                queue.poll();
                queue.offer(val);
            }
        } else {
            queue.offer(val);
        }
        return queue.peek();
    }
}
