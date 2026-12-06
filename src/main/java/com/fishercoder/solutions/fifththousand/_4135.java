package com.fishercoder.solutions.fifththousand;

import java.util.ArrayDeque;
import java.util.Queue;

public class _4135 {
    public static class Solution1 {
        private final int[] directions = {-1, 0, 1, 0, -1}; // U, R, D, L
        private final int[] masks = {1, 2, 4, 8};     // 1<<0, 1<<1, 1<<2, 1<<3

        public int minStepsToTarget(int[][] grid, int[] target) {
            int m = grid.length;
            int n = grid[0].length;
            boolean[][] visited = new boolean[m][n];
            Queue<int[]> queue = new ArrayDeque<>();

            for (int i = 0; i < m; i++) {
                if ((grid[i][0] & 8) != 0 && !visited[i][0]) {
                    visited[i][0] = true;
                    queue.offer(new int[]{i, 0});
                }
                if ((grid[i][n - 1] & 2) != 0 && !visited[i][n - 1]) {
                    visited[i][n - 1] = true;
                    queue.offer(new int[]{i, n - 1});
                }
            }
            for (int j = 0; j < n; j++) {
                if ((grid[0][j] & 1) != 0 && !visited[0][j]) {
                    visited[0][j] = true;
                    queue.offer(new int[]{0, j});
                }
                if ((grid[m - 1][j] & 4) != 0 && !visited[m - 1][j]) {
                    visited[m - 1][j] = true;
                    queue.offer(new int[]{m - 1, j});
                }
            }

            int steps = 1;
            while (!queue.isEmpty()) {
                int size = queue.size();
                for (int s = 0; s < size; s++) {
                    int[] curr = queue.poll();
                    int row = curr[0];
                    int col = curr[1];

                    if (row == target[0] && col == target[1]) {
                        return steps;
                    }

                    int cellMask = grid[row][col];
                    for (int d = 0; d < 4; d++) {
                        if ((cellMask & masks[d]) != 0) {
                            int nextRow = row + directions[d];
                            int nextCol = col + directions[d + 1];
                            if (nextRow >= 0 && nextRow < m && nextCol >= 0 && nextCol < n && !visited[nextRow][nextCol]) {
                                visited[nextRow][nextCol] = true;
                                queue.offer(new int[]{nextRow, nextCol});
                            }
                        }
                    }
                }
                steps++;
            }
            return -1;
        }
    }
}
