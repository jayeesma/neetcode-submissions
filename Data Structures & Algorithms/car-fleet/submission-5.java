class Solution {
    public int carFleet(int target, int[] position, int[] speed) {

        int n = position.length;
        if(n==0) return -1;
        int[][] pair = new int[n][2];
        for(int i=0;i<n;i++) {
            pair[i][0] = position[i];
            pair[i][1] = speed[i];
        }

        Arrays.sort(pair, Comparator.comparingInt((int[] a) -> a[0]).reversed());

        double prevTime = (double)(target-pair[0][0])/pair[0][1];
        int fleet = 1;

        for(int i=1;i<n;i++) {
            double currentTime = (double) (target-pair[i][0])/pair[i][1];
            if(prevTime<currentTime) {
                fleet++;
                prevTime = currentTime;
            }
        }
        return fleet;
    }
}


