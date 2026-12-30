class Solution {
    public String kthDistinct(String[] arr, int k) {
          int ans=0;
      Map<String, Integer> str = new LinkedHashMap<>();
        
        for (int i = 0; i < arr.length; i++) {
            str.put(arr[i], str.getOrDefault(arr[i], 0) + 1);
        }
        
       
        for (Map.Entry<String, Integer> entry : str.entrySet()) {
            if (entry.getValue() == 1) {
                ans++;
                if (ans == k) {
                    return (entry.getKey());
                
                }
            }
        }
        return "";
        
    }
}