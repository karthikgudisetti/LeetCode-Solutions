class Solution {
    public int climb(int n,int i,int a,int b){
        if(i==n)return b;
        return climb(n,i+1,b,a+b);
    }
    
    public int climbStairs(int n) {
     
     return climb(n,0,0,1);
        
    }
}