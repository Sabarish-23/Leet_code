class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Map<Integer,Integer> mp=new HashMap<>();
        for(int b:bulbs){
            mp.put(b,mp.getOrDefault(b,0)+1);
        }
        List<Integer> li=new ArrayList<>();
        for (Map.Entry<Integer, Integer> e : mp.entrySet()) {
           if(e.getValue()%2==1){
            li.add(e.getKey());
           }
        }
        Collections.sort(li);
        return li;
    }
}