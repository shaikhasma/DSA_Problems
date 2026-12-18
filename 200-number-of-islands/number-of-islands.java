class Solution {
    public int numIslands(char[][] grid) {
        
        int ans = 0;
        boolean [][] visited = new boolean[grid.length][grid[0].length];

        for(int row = 0; row < grid.length; row++){
            for(int col = 0; col < grid[0].length; col++){
                if(grid[row][col] =='1' && visited[row][col] == false){
                    dfs(grid, visited, row, col);
                    ans++;
                }
            }
        }
        return ans;
    }

    void dfs(char[][] grid, boolean[][] visited, int  row, int col){

        if(row >= 0 && row <= grid.length -1 && col >=0 && col <= grid[0].length -1 &&
        grid[row][col] == '1' && visited[row][col] == false){
            visited[row][col] = true;
            //L
                dfs(grid, visited, row, col-1);
            //T
                dfs(grid, visited, row - 1, col);
            //R
                dfs(grid, visited, row, col+1);
            //D
                dfs(grid, visited, row+1, col);
        }
    }
}