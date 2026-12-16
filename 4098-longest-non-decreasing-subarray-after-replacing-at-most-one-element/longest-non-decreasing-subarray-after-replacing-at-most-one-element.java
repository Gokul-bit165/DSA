class Solution {
    public int longestSubarray(int[] nums) {
        int n=nums.length;
        if(n<=2){
            return n;
        }
        int[] left=new int[n];
        int[] right=new int[n];
        left[0]=1;
        int max=1;
        for(int i=1;i<n;i++){
            if(nums[i-1]<=nums[i]){
                left[i]=left[i-1]+1;
            }else{
                left[i]=1;
            }
            if(left[i]>max){
                max=left[i];
            }
        }
        right[n-1]=1;
        for(int i=n-2;i>=0;i--){
            if(nums[i]<=nums[i+1]){
                right[i]=right[i+1]+1;
            }else{
                right[i]=1;
            }
        }
        int ans=Math.min(n,max+1);
        for(int i=1;i<n-1;i++){
            if(nums[i-1]<=nums[i+1]){
                int merged=left[i-1]+1+right[i+1];
                if(merged>ans){
                    ans=merged;
                }
            }
        }
        return ans;
    }
}
