class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int n=bulbs.size();
        List<Integer> ans=new ArrayList<>();
        if(n==0) return ans;
        int[] arr=new int[101];
        for(int i=0;i<n;i++){
            int a=bulbs.get(i);
            if(arr[a]==0) arr[a]=1;
            else arr[a]=0;
        }
        for(int i=0;i<101;i++){
            if(arr[i]==1) ans.add(i);
        }
        Collections.sort(ans);
        return ans;
    }
}