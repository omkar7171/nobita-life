
package com.example.gol;

import java.util.Random;

public class GameOfLife {
    private final int rows;
    private final int cols;
    private boolean[][] grid;

    public GameOfLife(int rows, int cols, Long seed) {
        if (rows <= 0 || cols <= 0) throw new IllegalArgumentException("rows/cols must be positive");
        this.rows = rows;
        this.cols = cols;
        this.grid = new boolean[rows][cols];
        Random r = (seed == null) ? new Random() : new Random(seed);
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                this.grid[i][j] = r.nextBoolean();
            }
        }
    }

    public GameOfLife(boolean[][] initial) {
        this.rows = initial.length;
        this.cols = initial[0].length;
        this.grid = new boolean[rows][cols];
        for (int i=0; i<rows; i++) {
            System.arraycopy(initial[i], 0, grid[i], 0, cols);
        }
    }

    public void step() {
        boolean[][] next = new boolean[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                int alive = aliveNeighbors(i, j);
                if (grid[i][j]) {
                    next[i][j] = (alive == 2 || alive == 3);
                } else {
                    next[i][j] = (alive == 3);
                }
            }
        }
        grid = next;
    }

    private int aliveNeighbors(int r, int c) {
        int count = 0;
        for (int i = -1; i <= 1; i++) {
            for (int j = -1; j <= 1; j++) {
                if (i == 0 && j == 0) continue;
                int rr = r + i;
                int cc = c + j;
                if (rr >= 0 && rr < rows && cc >= 0 && cc < cols && grid[rr][cc]) {
                    count++;
                }
            }
        }
        return count;
    }

    public boolean[][] getGrid() {
        boolean[][] copy = new boolean[rows][cols];
        for (int i=0;i<rows;i++) {
            System.arraycopy(grid[i], 0, copy[i], 0, cols);
        }
        return copy;
    }

    public int getRows() { return rows; }
    public int getCols() { return cols; }
}
