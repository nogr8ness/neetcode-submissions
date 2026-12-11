class Solution:
    def uniquePaths(self, m: int, n: int) -> int:
        # start at bottom right
        # go up or left
        # grid[m-1][j] -> 1
        # grid[i][n-1] -> 1
        # dp[i][j] = dp[i+1][j] + dp[i][j+1]

        dp = [[0 for _ in range(n)] for _ in range(m)]
        
        # bottom row
        for i in range(m):
            dp[i][n-1] = 1
        
        # right col
        for j in range(n):
            dp[m-1][j] = 1
        
        for i in range(m-2, -1, -1):
            for j in range(n-2, -1, -1):
                dp[i][j] = dp[i+1][j] + dp[i][j+1]

        return dp[0][0]