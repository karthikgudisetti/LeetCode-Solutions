class Solution {
    public boolean isPalindrome(String s) {
        
        String str="";
        s=s.toLowerCase();
      for(int i=0;i<s.length();i++){
            if((s.charAt(i)-'a')>=0 && (s.charAt(i)-'a')<=25 || ((s.charAt(i))>=48 && (s.charAt(i))<=57)){
                str+=s.charAt(i);
            }
          

      }
      int left=0;
      int right=str.length()-1;
      while(left<=right){
        if(str.charAt(left)!=str.charAt(right)){
            return false;
        }
        left++;
        right--;
      }
     
        

        return true;
    }
}