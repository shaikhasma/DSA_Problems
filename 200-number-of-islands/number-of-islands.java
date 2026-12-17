class Node{
    int row;
    int col;

    public Node(int row, int col){
        this.row = row;
        this.col = col;
    }
}

class Solution {
    public int numIslands(char[][] grid) {

        boolean[][] visited = new boolean[grid.length][grid[0].length];
        int ans = 0;

        for(int row = 0; row < grid.length; row++){
            for (int col = 0; col < grid[0].length; col++){
                if(grid[row][col] == '1' && visited[row][col] == false){
                    bfs(grid, visited, row, col);
                    ans++;
                }
            }
        }
        return ans;
    }

    void bfs(char[][] grid, boolean[][] visited, int row, int col){
        Queue<Node> q = new LinkedList<>();

        q.add(new Node(row, col));

        while(!q.isEmpty()){
            Node node = q.poll();
            // L T R D
            int[] deltaRow = {0, -1, 0, 1};
            int[] deltaCol = {-1, 0, 1, 0};

            for(int index = 0; index <= 3; index++){
                int newRow = node.row + deltaRow[index];
                int newCol = node.col + deltaCol[index];

                if(newRow >= 0 && newRow <= grid.length - 1 && newCol >= 0 && newCol <= grid[0].length - 1 &&
                    grid[newRow][newCol]== '1' && visited[newRow][newCol] == false){
                        q.add(new Node(newRow, newCol));
                        visited[newRow][newCol] = true;
                    }
            }
        }
    }
}