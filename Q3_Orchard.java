// NOTE: Source code is given afte this explaination 

/*
O T O O
O T O T
T T O T
O T O T

Problem : 
i have to find groups of connected ‘T’

Connections allowed:

up, down, left, right
diagonals (important!)

Total 8 directions

Each group = one orchard

Output = size of each orchard


*/ 


// This is treated as a connected components problem
// using DFS to count each orchard

/*
idea:
Start from one tree --> explore all its neighbors --> count --> done

my approach: 
Loop through matrix
If you find ‘T’ and not visited:
start DFS
count connected trees
Store size
Continue
*/ 


public class Q3_Orchard {

    static int rows = 4;
    static int cols = 4;

    // 8 directions (including diagonals)
    static int[] dx = {-1, -1, -1, 0, 0, 1, 1, 1};
    static int[] dy = {-1, 0, 1, -1, 1, -1, 0, 1};

    // DFS function
    public static int dfs(char[][] grid, boolean[][] visited, int x, int y) {

        // mark visited
        visited[x][y] = true;

        int count = 1; // current tree

        // check all 8 directions
        for (int i = 0; i < 8; i++) {
            int newX = x + dx[i];
            int newY = y + dy[i];

            if (isValid(grid, visited, newX, newY)) {
                count += dfs(grid, visited, newX, newY);
            }
        }

        return count;
    }

    // check valid move
    public static boolean isValid(char[][] grid, boolean[][] visited, int x, int y) {
        return (x >= 0 && x < rows &&
                y >= 0 && y < cols &&
                grid[x][y] == 'T' &&
                !visited[x][y]);
    }

    public static void main(String[] args) {

        char[][] grid = {
                {'O','T','O','O'},
                {'O','T','O','T'},
                {'T','T','O','T'},
                {'O','T','O','T'}
        };

        boolean[][] visited = new boolean[rows][cols];

        System.out.print("Orchard sizes: ");

        // traverse matrix
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {

                if (grid[i][j] == 'T' && !visited[i][j]) {

                    int size = dfs(grid, visited, i, j);

                    System.out.print(size + " ");
                }
            }
        }
    }
}






