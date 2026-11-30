class Solution {
    public List<String> stringMatching(String[] words) {
        
        HashSet<String> ans = new HashSet<>();

        for(int i=0; i<words.length; i++){

            for(int j=0; j<words.length; j++){

                 String word = words[i];
                 String pat = words[j];

                  if(i != j){

                       if(word.contains(pat)){
                            ans.add(pat);
                       }
                  }
            }
        }

        return new ArrayList<>(ans);
    }
}
