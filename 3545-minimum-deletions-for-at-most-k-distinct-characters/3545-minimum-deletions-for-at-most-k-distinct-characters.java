class Solution {
    public int minDeletion(String s, int k) {
        int[] arr= new int[26];
        for(int i=0;i<s.length();i++){
            arr[(int)s.charAt(i)-'a']++;
        }
        Arrays.sort(arr);
        int ans=0;
        
     
        for(int i=arr.length-k-1;i>=0;i--){
          ans+=arr[i];
        }
        return ans;
       
    }
}