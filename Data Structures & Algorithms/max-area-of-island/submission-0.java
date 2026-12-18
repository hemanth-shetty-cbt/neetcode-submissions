class Solution {
    public int maxAreaOfIsland(int[][] grid) {

        int r = grid.length;
        int c = grid[0].length;

        int maxArea = 0;
        int[][] visit = new int[r][c];

        for (int i=0; i<r; i++) {

            for (int j=0; j<c; j++) {

                if (visit[i][j] == 0 && grid[i][j] == 1) {

                    int area = dfs(grid, visit, i, j);
                    maxArea = Math.max(area, maxArea);
                }
            }
        }

        return maxArea;
        
    }

    public int dfs(int[][] grid, int[][] visit, int r, int c) {

        int row = grid.length;
        int col = grid[0].length;

        visit[r][c] = 1;

        int[] mrow = {-1,0,1,0};
        int[] mcol = {0,-1,0,1};
        int area = 1;

        for (int i=0; i<4; i++) {

            int newrow = r + mrow[i];
            int newcol = c + mcol[i];

            if (newrow >=0  && newrow < row && newcol >=0 && newcol < col && 
            grid[newrow][newcol] == 1 && visit[newrow][newcol] == 0) {

                area = area + dfs(grid, visit, newrow, newcol);
            }
        }
        
        return area;
    }
}
