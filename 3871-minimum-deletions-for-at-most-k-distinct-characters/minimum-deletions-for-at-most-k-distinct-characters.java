class Solution {
    public int minDeletion(String s, int k) {
        int n=s.length();
        int[] arr=new int[26];
        int distcnt=0;
        for(int i=0;i<n;i++){
            char ch=s.charAt(i);
            if(arr[ch-'a']==0){
                distcnt++;
            }
            arr[ch-'a']++;

        }
        Arrays.sort(arr);
        if(distcnt<=k) return 0;
        PriorityQueue<Integer> minheap=new PriorityQueue<>();
        for(int i=0;i<26;i++){
            if(arr[i]>0){
                minheap.add(arr[i]);
            }
        }
        int bal=distcnt-k;
        int ans=0;
        while(bal-->0){
             ans+=minheap.poll();

        }
        return ans;


    }
}