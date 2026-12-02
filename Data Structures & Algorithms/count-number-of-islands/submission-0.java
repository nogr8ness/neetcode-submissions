class Solution {

    /*
        Approach
        -Look for any '1' entry by looping through grid
        -Increment answer by 1 (we found an island)
        -Find all adjacent '1' entries - dfs,
        -Turn those into '0' entries
        -Repeat until reach end of grid
        -O(m*n) time, O(1) space
    */

    public int numIslands(char[][] grid) {
        int islands = 0;

        for(int r = 0; r < grid.length; r++) {
            for(int c = 0; c < grid[0].length; c++) {
                if(grid[r][c] == '1') {
                    islands++;
                    search(grid, r, c);
                }
            }
        }

        return islands;
    }

    public void search(char[][] grid, int r, int c) {
        //Invalid index
        if(r < 0 || r >= grid.length || c < 0 || c >= grid[0].length)
            return;
        
        if(grid[r][c] == '0')
            return;
        
        grid[r][c] = '0';

        search(grid, r-1, c);
        search(grid, r+1, c);
        search(grid, r, c-1);
        search(grid, r, c+1);
    }
}
