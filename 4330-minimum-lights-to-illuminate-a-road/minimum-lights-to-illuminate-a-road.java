class Solution {
    public int minLights(int[] l) {
        int n=l.length;
        int[] lb=new int[n+1];
        for(int i=0;i<n;i++){
            if(l[i] > 0) {
                int left = Math.max(0, i-l[i]);
                int right = Math.min(n-1, i+l[i]);
                lb[left]++;
                lb[right+1]--;
                
            }
        }
        boolean[] bo=new boolean[n];
        int sum=0;
        for(int i=0;i<n;i++){
            sum+=lb[i];
            bo[i]=sum>0;
        }
        int ans=0;
        for(int i=0;i<n;i++){
            if(!bo[i]){
                ans++;
                bo[i] = true;
                if(i+1 < n) bo[i+1] = true;
                if(i+2 < n) bo[i+2] = true;
            }
        }
        return ans;
    }
}