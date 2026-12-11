class Solution {

    public int eraseOverlapIntervals(int[][] intervals) {

       int n = intervals.length;

       Arrays.sort(intervals,  Comparator.comparingInt(b->b[1]));

       int curr = intervals[0][1];    int cnt = 1;

       for(int i=0; i<n; i++){

            if(intervals[i][0] >= curr){
                 cnt++;
                 curr = intervals[i][1];
            }
       }

       return intervals.length - cnt;

    }
}
