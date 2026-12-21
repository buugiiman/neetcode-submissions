class Solution {
    public int numIslands(char[][] grid) {
        int count = 0;

        int m = grid.length;
        int n = grid[0].length;

        boolean[][] visit = new boolean[m][n];

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (!visit[i][j] && grid[i][j] == '1') {
                    count++;
                    bfs(grid, visit, i, j, m, n);
                }
            }
        }

        return count;
    }

    private void bfs(char[][] grid, boolean[][] visit, int row, int col, int m, int n) {
        grid[row][col] = '0';
        visit[row][col] = true;

        Queue<int[]> q = new LinkedList<>();
        q.add(new int[]{row, col});

        int[][] directions = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

        while (!q.isEmpty()) {
            int[] curr = q.poll();

            for (int i = 0; i < directions.length; i++) {
                int r = curr[0] + directions[i][0];
                int c = curr[1] + directions[i][1];

                if (r < 0 || r >= m || c < 0 || c >= n || grid[r][c] == '0' || visit[r][c]) {
                    continue;
                }

                q.add(new int[]{r, c});
                grid[r][c] = '0';
                visit[r][c] = true;

            }
        }
    }
}
