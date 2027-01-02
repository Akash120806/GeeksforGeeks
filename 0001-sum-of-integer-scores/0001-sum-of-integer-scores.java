class Solution {
    public int scoresSum(int[] nums) {
      
        int score = 0 ; 
        for(int i = 0 ; i<nums.length ; i++){
            HashMap<Character , Integer >  map = new HashMap<>();
            String s=Integer.toString(nums[i]);
            for(int j = 0 ;j< s.length() ; j++ ){
                if(map.containsKey(s.charAt(j))){
                    map.put(s.charAt(j),map.get(s.charAt(j))+1);
                }
                else{
                    map.put(s.charAt(j),1);
                }
            }
            for(char key :map.keySet()){
                int val = map.get(key);
                if(val>1){
                    int ch = key - '0';
                    score= score+(ch*val);
                }
            }
        }
        return score;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna