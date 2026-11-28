class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        List<Integer> list = new ArrayList<>();
        for(int i=0;i<temperatures.length;i++) {
            boolean flag = false;
            int j = i+1;
            while (j<temperatures.length) {
                if(temperatures[i]<temperatures[j]) {
                    flag= true;
                    break;
                } 
                j++;
                
            }
            if(flag) {
                list.add(j-i);
            } else {
                list.add(0);
            }
            
        }
        return list.stream().mapToInt(Integer::intValue).toArray();
    }
}