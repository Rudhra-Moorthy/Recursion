package backtracking;

// With backtracking

import java.util.Arrays;

public class AllDirections {

    public static void main(String[] args) {

        boolean[][] maze = {
                {true, true, true},
                {true, true, true},
                {true, true, true}
        };

        allPaths("", maze, 0, 0);

        System.out.println("\nprint the path: ");
        int[][] path = new int[maze.length][maze[0].length];
        printPath("", maze, 0, 0, path, 1);

    }

    static void allPaths(String p, boolean[][] maze, int r, int c) {
        if(r == maze.length - 1 && c == maze[0].length - 1) {
            System.out.println(p);
            return;
        }

        // Moving to another cell either right or left or down or up.
        // If the cell is false, won't allow it to move.
        if(!maze[r][c]) {
            return;
        }

        // I am considering this block in my path.
        maze[r][c] = false;

        // Move to down
        if(r < maze.length - 1) {
            allPaths(p + "D", maze, r + 1, c);
        }

        // Move to right
        if(c < maze[0].length - 1) {
            allPaths(p + "R", maze, r,  c + 1);
        }

        // Move to Up
        if(r > 0) {
            allPaths(p + "U", maze,  r - 1, c);
        }

        // Move to left
        if(c > 0) {
            allPaths(p + "L", maze, r, c - 1);
        }

        // this line is where the function will be over
        // so before the function ets removed, also remove the changes that were made by the function.
        maze[r][c] = true;
    }

    static void printPath(String p, boolean[][] maze, int r, int c, int[][] path, int step) {

        if (r == maze.length - 1 && c == maze[0].length - 1) {
            path[r][c] = step;
            for (int[] arr : path) {
                System.out.println(Arrays.toString(arr));
            }
            System.out.println(p + "\n");
            return;
        }
        if(!maze[r][c]) {
            return;
        }

        maze[r][c] = false;
        path[r][c] = step;

        if(r < maze.length - 1) {
            printPath(p + "D", maze, r + 1, c, path, step + 1);
        }

        if(c < maze[0].length - 1) {
            printPath(p + "R", maze, r, c + 1, path, step + 1);
        }

        if(r > 0) {
            printPath(p + "U", maze, r - 1, c, path, step + 1);
        }

        if(c > 0) {
            printPath(p + "L", maze, r, c - 1, path, step + 1);
        }

        maze[r][c] = true;
        path[r][c] = 0;

    }

}

