class Solution {
    public int longestValidSubarray(int[] nums) {
    int maxl=0 ; 
    if(nums.length<=1)return 0;
    for(int i= 0 ; i<nums.length ; i++){
       HashSet<Integer> arr = new HashSet<>();
       long sum =0 ;
       for(int j = i ; j <nums.length  ; j++ ){
           arr.add(nums[j]);
           sum+=nums[j];
           long len = j-i+1;
           long div = sum%len;
           long avg = sum/len;
                                          
           if(div==0 ){
               if(!arr.contains((int) avg)){
                    maxl=Math.max(maxl, (int)len); 
               }
           }
          
          
         } 
        
        }
    return maxl;
    }
    
    
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna