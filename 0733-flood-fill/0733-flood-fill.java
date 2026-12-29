class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
       int old=image[sr][sc];
       if(old==color) return image;
       dfs(image,sr,sc,old,color);
       return image;
        
    }
    private void dfs(int[][] img,int row,int col,int old,int color){
        if(row<0 || col<0 || row>=img.length || col>=img[0].length || img[row][col]!=old) return;
        img[row][col]=color;
        dfs(img,row+1,col,old,color); //down
        dfs(img,row-1,col,old,color); //up
        dfs(img,row,col+1,old,color); //right
        dfs(img,row,col-1,old,color); // left
    }
}