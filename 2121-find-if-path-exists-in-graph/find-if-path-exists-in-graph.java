class Solution {
    public boolean validPath(int n, int[][] edges, int s, int d) {
        ArrayList<ArrayList<Integer>> a=new ArrayList<>();
        for(int i=0;i<n;i++){
            a.add(new ArrayList<>());
        }
        for(int i=0;i<edges.length;i++){
            a.get(edges[i][0]).add(edges[i][1]);
            a.get(edges[i][1]).add(edges[i][0]);
        }
        Set<Integer> se=new HashSet<>();
        boolean ans=dfs(se,a,s,d);
        return ans;
    }
    public boolean dfs(Set<Integer> se,ArrayList<ArrayList<Integer>> a,int s,int d){
        if(s==d) return true;
        se.add(s);
        for(int t:a.get(s)){
            if(!se.contains(t)){
                if(dfs(se,a,t,d)){
                    return true;
                }
            }
        }
        return false;
    }
}