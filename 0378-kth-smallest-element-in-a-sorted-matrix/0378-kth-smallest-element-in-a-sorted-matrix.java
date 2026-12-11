class Solution {
    public int kthSmallest(int[][] matrix, int k) {
        int n= matrix[0].length;
        int m= matrix.length;
        int a=0;
        int arr[] = new  int[n*m];
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                arr[a]=matrix[i][j];
                a++;
            }

        }
        Arrays.sort(arr);
        return arr[k-1];
        
    }
}