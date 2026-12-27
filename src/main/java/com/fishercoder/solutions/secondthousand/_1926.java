package com.fishercoder.solutions.secondthousand;

import java.util.LinkedList;
import java.util.Queue;

public class _1926 {
    public static class Solution1 {
        int[] directions = new int[]{0, 1, 0, -1, 0};

        public int nearestExit(char[][] maze, int[] entrance) {
            int m = maze.length;
            int n = maze[0].length;
            Queue<int[]> queue = new LinkedList<>();
            queue.offer(new int[]{entrance[0], entrance[1]});
            boolean[][] visited = new boolean[m][n];
            visited[entrance[0]][entrance[1]] = true;
            int steps = 0;
            while (!queue.isEmpty()) {
                int size = queue.size();
                for (int j = 0; j < size; j++) {
                    int[] curr = queue.poll();
                    for (int i = 0; i < directions.length - 1; i++) {
                        int nextX = curr[0] + directions[i];
                        int nextY = curr[1] + directions[i + 1];
                        if (nextX >= 0 && nextX < m && nextY >= 0 && nextY < n && maze[nextX][nextY] == '.' && !visited[nextX][nextY]) {
                            if (nextX == m - 1 || nextY == n - 1 || nextX == 0 || nextY == 0) {
                                return steps + 1;
                            }
                            visited[nextX][nextY] = true; // mark it to be visited at offering time instead of at polling time will guarantee that each node gets visited at most once.
                            queue.offer(new int[]{nextX, nextY});
                        }
                    }
                }
                steps++;
            }
            return -1;
        }
    }
}
