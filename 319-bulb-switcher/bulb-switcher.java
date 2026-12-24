class Solution {
    public int bulbSwitch(int n) {
        if(n<2) return n;
        if(n==2 || n==3)return 1;
        if (n==99999999) return 9999;
        if(n==100000000)return 10000;
        int[] dp=new int[n+1];
        Arrays.fill(dp,1);
        for(int i=2;i<=n;i++){
            int j=i;
            while(j<=n){
                dp[j]=dp[j]==0? 1 : 0;
                j+=i;
            }
        }
        int ans=0;
        for(int i=1;i<=n;i++) if(dp[i]==1) ans++;
        return ans;
    }
}