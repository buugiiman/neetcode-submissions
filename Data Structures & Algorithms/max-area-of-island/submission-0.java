class Solution {
    public int maxAreaOfIsland(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        boolean[][] visited = new boolean[m][n];
        int maxArea = 0;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (!visited[i][j] && grid[i][j] == 1) {
                    maxArea = Math.max(maxArea, calcMaxArea(grid, visited, m, n, i, j));
                }
            }
        }

        return maxArea;
    }

    private int calcMaxArea(int[][] grid, boolean[][] visited, int m, int n, int r, int c) {
        Queue<int[]> q = new LinkedList<>();
        q.add(new int[]{r, c});
        int res = 1;
        visited[r][c] = true;

        int[][] directions = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

        while (!q.isEmpty()) {
            int[] curr = q.poll();

            for (int[] dir : directions) {
                int row = curr[0] + dir[0];
                int col = curr[1] + dir[1];

                if (row < 0 || row >= m || col < 0 || col >= n || visited[row][col] || grid[row][col] == 0) {
                    continue;
                }

                q.add(new int[]{row, col});
                visited[row][col] = true;
                res += 1;
            }
        }

        return res;
    }
}
