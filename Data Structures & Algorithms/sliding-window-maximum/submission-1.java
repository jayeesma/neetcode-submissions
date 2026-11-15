class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int i=0;
        int max=0;
        List<Integer> list = new ArrayList<>();
        PriorityQueue<Integer> heap = new PriorityQueue<>((a,b)-> b-a);
        for(int j=0;j<nums.length;j++) {
            heap.offer(nums[j]);

            if(j-i+1==k) {
                max = heap.peek();
                list.add(max);

                heap.remove(nums[i]);
                i++;
               
            }
        }
        System.out.println(list);

        return list.stream().mapToInt(Integer::intValue).toArray();
    }
}




