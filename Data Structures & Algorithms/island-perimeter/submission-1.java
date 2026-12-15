class Solution {
    public int islandPerimeter(int[][] grid) {

        int rows = grid.length;
        int cols = grid[0].length;

        int[] mrow = {-1,0,1,0};
        int[] mcol =  {0,1,0,-1};
        int peri = 0;

        for (int i=0; i<rows; i++) {

            for (int j=0; j<cols; j++) {

                if (grid[i][j] == 1) {

                for (int k=0; k<4; k++) {

                    int newrow = mrow[k] + i;
                    int newcol = mcol[k] + j;

                    if (newrow < 0 || newrow >= rows || newcol < 0 || newcol >= cols ||
                    grid[newrow][newcol] == 0) {
                        peri ++;

                    }
                }

                }
            }
        }

        return peri;
        
    }
}