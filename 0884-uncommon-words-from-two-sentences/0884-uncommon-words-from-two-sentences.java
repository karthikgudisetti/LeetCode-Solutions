class Solution {
    public String[] uncommonFromSentences(String s1, String s2) {
         Map<String,Integer> map= new HashMap<>();
        String[] words1 = s1.split(" ");
        String[] words2=s2.split(" ");
        for(String s:words1){
            map.put(s,map.getOrDefault(s,0)+1);
        }
        for(String s:words2){
            map.put(s,map.getOrDefault(s,0)+1);
        }
        int ans=0;
       for (Integer value : map.values()) {
        if(value==1) ans++;
        }
        String[] str= new String[ans];
        int i=0;
        for (Map.Entry<String, Integer> entry : map.entrySet()) {
    String key = entry.getKey();
    Integer value = entry.getValue();
    if(value==1){str[i]=key;i++;}
   }
  return str;
        
    }
}