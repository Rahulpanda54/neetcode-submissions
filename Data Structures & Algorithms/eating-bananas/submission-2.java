class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        
        int max = piles[0];

        for(int i=0; i<piles.length; i++){
            max = Math.max(max, piles[i]);
        }

          int st = 1;   int end = max;  int ans = -1;

          while(st <= end){

            int mid = (st + end)/2;

            if(isValid(piles, h, mid)){
                ans = mid;
                end=mid-1;
            }

            else{
                  st = mid+1;
            }
          }

          return ans;
    }

    public boolean isValid(int arr[], int h, int speed){

        int hour = 0;

        for(int i=0; i<arr.length; i++){

            if(arr[i] % speed == 0){
                hour += arr[i]/speed;
            }

            else{
                   hour += (arr[i]/speed)+1;
            }

            if(hour > h){
                return false;
            }
        }

        return true;
    }
}
