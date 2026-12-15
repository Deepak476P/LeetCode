class Solution {
    public int[] runningSum(int[] nums) {
        int n=nums.length;
        int[] sum=new int[n];
        int s1=nums[0];
        sum[0]=s1;

        for(int i=1;i<n;i++){
            sum[i]=s1+nums[i];
            s1=sum[i];
        }
        return sum;
    }
}