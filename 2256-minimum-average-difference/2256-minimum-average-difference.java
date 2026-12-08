class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        long[] p=new long[n];
        p[0]=nums[0];
        for(int i=1;i<n;i++){
            p[i]=p[i-1]+nums[i];
        }
        int minIdx=n;
        long min=Long.MAX_VALUE;
        for(int i=0;i<n;i++){
            long l=p[i]/(i+1) ;
            long r= ( i == n-1 ) ? 0 : (p[n-1]-p[i] ) / (n-i-1) ;
            long diff=Math.abs(l-r);
            if(diff<min){
                min=diff;
                minIdx=i;
            }
        }
        return minIdx;

    }
}