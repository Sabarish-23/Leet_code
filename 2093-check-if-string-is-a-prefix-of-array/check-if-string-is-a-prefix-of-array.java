class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int n=words.length;
        String t="";
        for(int i=0;i<n;i++){
            t+=words[i];
            if(t.equals(s)){
                return true;
             }
        }
        
        return false;
    }
}