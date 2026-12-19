class Solution {
    public int countSubarrays(int[] nums) {
        // int count = 0 ;
        // int k =0;
        // int j = nums.length;
        // for(int i =1 ; i< nums.length ; i++){
                
        //         if(nums[i]==nums[k]){
        //             count ++; 
                   
        //             k++;
        //             i=k;
                
        //          }
        //      if(i==j-1 && k<=j-2){
        //             k=k+1;
        //             i=k ;
        //      }
        // }
        // return count ; 
        // for(int k = 0; k < nums.length; k++) {
        //     for(int i = k + 1; i < nums.length; i++) {

        //         if(nums[i] == nums[k]) {
        //             count++;
        //             break;
        //         }
        //     }
        // }

        // return count;
        int count =0 ;
        HashMap<Integer , Integer> map = new HashMap<Integer,Integer>();
        for(int i =0 ; i<nums.length ; i++){
            if(map.containsKey(nums[i])){
                map.put(nums[i],map.get(nums[i]) + 1);
                int x = map.get(nums[i]);

                    count++;
                
                
            }
            else{
                map.put(nums[i],1 );
            }
            
        }
        return count;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna