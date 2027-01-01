/*
Question: Given a grid of '1's (land) and '0's (water), count the number
of islands. An island is formed by connecting adjacent land cells
horizontally or vertically.

Sample Input:
grid = {
    {'1', '1', '0', '0'},
    {'1', '0', '0', '1'},
    {'0', '0', '1', '0'},
    {'0', '0', '0', '0'}
}

Sample Output:
3
*/
public class NumberOfIslands {
    public static int countIslands(char[][] grid) {
        int islands = 0;
        for (int r = 0; r < grid.length; r++) {
            for (int c = 0; c < grid[r].length; c++) {
                if (grid[r][c] == '1') {
                    islands++;
                    sink(grid, r, c); // mark this whole island visited
                }
            }
        }
        return islands;
    }

    private static void sink(char[][] grid, int r, int c) {
        if (r < 0 || r >= grid.length || c < 0 || c >= grid[r].length
                || grid[r][c] != '1') {
            return;
        }
        grid[r][c] = '0';
        sink(grid, r + 1, c);
        sink(grid, r - 1, c);
        sink(grid, r, c + 1);
        sink(grid, r, c - 1);
    }

    public static void main(String[] args) {
        char[][] grid = {
            {'1', '1', '0', '0'},
            {'1', '0', '0', '1'},
            {'0', '0', '1', '0'},
            {'0', '0', '0', '0'}
        };
        System.out.println(countIslands(grid));
    }
}
