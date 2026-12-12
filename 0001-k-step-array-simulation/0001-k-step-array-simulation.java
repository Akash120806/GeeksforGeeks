class Solution {
    public int[] simulateArray(int[] nums, int k) {
        int[] arr =nums.clone();;
        while(k>0){
            for(int i =0 ; i<nums.length;i++){
                arr[i]=nums[i]+update(nums, arr, i  );
            }
            nums=arr.clone();;
           
            k--;
        }
        return arr;
        
    }
    static int update(int [] nums, int[] arr ,  int i   ){
        int val=0;
        if(i!=0){
            if(nums[i]>nums[i-1]){
                val += 1;
                
            }
            
        }
        if(i< nums.length-1){
             if(nums[i]<=nums[i+1]){
                val-=1;
            }
            
        }
        return  val;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna