package backtracking;

import java.util.ArrayList;
import java.util.List;


// Without backtracking
public class Maze {

    public static void main(String[] args) {

        System.out.println("No of ways to reach the end of maze: " + countPath(3, 3));

        System.out.println("Path to reach the maze: ");
        path("", 3, 3);

        List<String> paths = new ArrayList<>();
        path("", 5, 4, paths);
        System.out.println(paths.size());

        List<String> pathsDiagonal = new ArrayList<>();
        pathDiagonal("", 3, 3, pathsDiagonal);
        System.out.println("Path including diagonal: " + pathsDiagonal.size());


        boolean[][] maze = {
                {true, true, true},
                {true, false, true},
                {true, true, true}
        };
        pathRestrictions("", maze, 0, 0);
    }

    // Returns the no. of paths to reach the destination in the maze.
    static int countPath(int r, int c) {
        if(r == 1 || c == 1) {
            return 1;
        }

        int left = countPath(r - 1, c);
        int right = countPath(r, c - 1);

        return left + right;
    }

    // Prints the paths to reach destination in the maze.
    static void path(String p, int r, int c) {
        if(r == 1 && c == 1) {
            System.out.println(p);
            return;
        }

        if(r > 1 ) {
            path(p + "D", r - 1, c);
        }
        if(c > 1) {
            path(p + "R", r, c - 1);
        }
    }

    // List of the paths to reach the destination in the maze.
    static void path(String p, int r, int c, List<String> paths) {
        if(r == 1 && c == 1) {
           paths.add(p);
            return;
        }

        if(r > 1 ) {
            path(p + "D", r - 1, c, paths);
        }
        if(c > 1) {
            path(p + "R", r, c - 1, paths);
        }
    }

    // Includes the moving direction only in right, diagonal and down
    static void pathDiagonal(String p, int r, int c, List<String> paths) {
        if(r == 1 && c == 1) {
            paths.add(p);
            return;
        }

        if(r > 1 && c > 1) {
            pathDiagonal(p + "D", r - 1, c - 1, paths);
        }

        if(r > 1 ) {
            pathDiagonal(p + "V", r - 1, c, paths);
        }
        if(c > 1) {
            pathDiagonal(p + "H", r, c - 1, paths);
        }
    }

    // Maze with restrictions.
    static void pathRestrictions(String p, boolean[][] maze, int r, int c) {
        if(r == maze.length - 1 && c == maze[0].length - 1) {
            System.out.println(p);
            return;
        }

        if(!maze[r][c]) {
            return;
        }

        if(r < maze.length - 1) {
            pathRestrictions(p + "D", maze, r + 1, c);
        }
        if(c < maze[0].length - 1) {
            pathRestrictions(p + "R", maze, r, c + 1);
        }
    }

}
