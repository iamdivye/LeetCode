class Solution {
    public int longestGoodSubsequence(int[] nums) {
        int n=nums.length;
        boolean[] p= new boolean[n];
        Arrays.fill(p,true);
        p[0]=false;
        if(n>1)
        p[1]=false;
        for(int i=2;i*i<n;i++){
            if(p[i]){
                for(int j=i*i;j<n;j+=i){
                    p[j]=false;
                }
            }
        }
        int dp[]= new int[n];
        Arrays.fill(dp,1);
        int a=1;
        for(int i=0;i<n;i++){
            for(int j=0;j<i;j++){
                int diff=i-j;
                if(p[diff]){
                    dp[i]=Math.max(dp[i],dp[j]+1);
                }
            }
            a=Math.max(a,dp[i]);
        }
        return a;
    }
    
}
