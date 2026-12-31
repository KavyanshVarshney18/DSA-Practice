class Solution {
    public int findCenter(int[][] edges) {
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i[] : edges){
            int v1 = i[0];
            int v2 = i[1];
            map.put(v1,map.getOrDefault(v1,0)+1);
            map.put(v2,map.getOrDefault(v2,0)+1);
        }
        for(int k : map.keySet()){
            if(map.get(k)==edges.length){
                return k;
            }
        }
        return 0;
    }
}