class Solution {
    public int[] topKFrequent(int[] nums, int k) {
      HashMap<Integer,Integer> map=new HashMap<>();
      for(int x:nums){
        map.put(x,map.getOrDefault(x,0)+1);
      }
      List<Integer> Unique=new ArrayList<>(map.keySet());
      Unique.sort((a,b)-> map.get(b)-map.get(a));
      int[] result=new int[k];
      for(int i=0;i<k;i++){
        result[i]=Unique.get(i);
      }
      return result;}}
