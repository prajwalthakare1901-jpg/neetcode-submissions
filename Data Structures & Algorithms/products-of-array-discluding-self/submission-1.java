class Solution {
    public int[] productExceptSelf(int[] nums) {

        int product=1;
        int indZero=0;
        int[] res=new int[nums.length];

        int count=0;
        
        for( int i=0;i<nums.length;i++){
            if(nums[i]==0){
                indZero=i;
                count++;
            }else{
                product = product*nums[i];
            }
        }

        if(count>1){
            return res;
        }else if(count==1){
            res[indZero]=product;
        }else{
            for(int i=0;i<nums.length;i++){
                res[i]=product/nums[i];
            }
        }

        return res;

    }
}  
