class Solution {
    public List<List<Integer>> fourSum(int[] nums, int target) {

        Arrays.sort(nums);
        
        HashSet<List<Integer>> ans = new HashSet<>();
        
        for(int i=0; i<nums.length-2; i++){
            for(int j=i+1; j<nums.length-1; j++){

            int k = j+1;    int l = nums.length-1;

            while(k < l){

         List<Integer> ds = new ArrayList<>();

            long sum = (long) nums[i] + nums[j] + nums[k] + nums[l];

            if(sum == target){

                  ds.add(nums[i]);
                  ds.add(nums[j]);
                  ds.add(nums[k]);
                  ds.add(nums[l]);

                  ans.add(ds);

                k++;
            }

            else if(sum < target){
                k++;
            }

            else{
                   l--;
              }
             }
           }
        }

        return new ArrayList<>(ans);
    }
}
