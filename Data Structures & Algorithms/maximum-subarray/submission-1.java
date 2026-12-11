class Solution {
    public int maxSubArray(int[] nums) {
        int sum=0;
        int max=nums[0];

        for(int i=0;i<nums.length;i++){
            sum+=nums[i];

           
           max= maxi(max,sum);
            
            if(sum<0)
                sum=0;
            
        }
        
        return max;
    }

    int maxi(int a, int b){
         if(a>b)
          return a;
         else
          return b;
    }
}
