class Solution {

    public int subtractProductAndSum(int n) {
        int product=1;
        int sub=0;
   
    int num=n;
    while(num>0){
        int last=num%10;
        num/=10;

        product*=last;
        sub+=last;
    }
 return product-sub;
        
    }
}