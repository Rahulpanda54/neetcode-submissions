class Solution {

    public int minEatingSpeed(int[] piles, int h) {
        
        int sum = 0;   int max = piles[0];

        for(int i=0; i<piles.length; i++){
            sum = sum + piles[i];
            max = Math.max(max, piles[i]);
        }

        int st = 1;   int end = max;   int ans = -1;

        while(st <= end){

            int mid = (st+end)/2;

            if(isEating(piles, h, mid)){
                ans = mid;
                end = mid-1;
            }

            else{
                  st = mid+1;
            }
        }

        return ans;
    }

    public boolean isEating(int arr[], int h,  int maxspd){

        int speed = 0;

        for(int i=0; i<arr.length; i++){

            if(arr[i] % maxspd == 0){
                speed = speed + (arr[i]/maxspd);
            }

            else{
                   speed = speed + (arr[i]/maxspd) + 1;
            }

            if(speed > h){
                return false;
            }
        }

            return true;
        }
    }
