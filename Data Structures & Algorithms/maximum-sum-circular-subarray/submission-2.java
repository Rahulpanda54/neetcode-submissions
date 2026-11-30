class Solution {

    public int maxSubarraySumCircular(int[] nums) {
        
        int max = Integer.MIN_VALUE;   int sum = 0;

        for(int i=0; i<nums.length; i++){
            sum = sum + nums[i];

            max = Math.max(max, sum);

            if(sum < 0){
                sum = 0;
            }
        }

        sum = 0;     int min  = Integer.MAX_VALUE;

        for(int i=nums.length-1; i>= 0; i--){

            sum = sum + nums[i];

            min = Math.min(min, sum);


            if(sum  > 0){
                sum = 0;
            }
        }

        int total = 0;

        for(int i : nums){
            total += i;
        }

        if(max < 0){
            return max;
        }

          return Math.max(max, total - min);

    }
}

