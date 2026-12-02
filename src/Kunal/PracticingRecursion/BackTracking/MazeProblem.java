package Kunal.PracticingRecursion.BackTracking;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MazeProblem {
    public static void printPaths(String path, int r, int c) {
        if (r == 1 && c == 1) {
            System.out.println(path);
            return;
        }
        if (c > 1) {
            printPaths(path + "R", r, c - 1);
        }
        if (r > 1) {
            printPaths(path + "D", r - 1, c);
        }
    }

    public static List<String> collectPaths(String path, int r, int c) {
        if (r == 1 && c == 1) {
            List<String> list = new ArrayList<>();
            list.add(path);
            return list;
        }

        List<String> result = new ArrayList<>();
        if (r > 1) {
            result.addAll(collectPaths(path + "D", r - 1, c));
        }

        if (c > 1) {
            result.addAll(collectPaths(path + "R", r, c - 1));
        }

        return result;
    }

    public static void collectPathsInMaze(String path, boolean[][] maze, int r, int c) {
        if (!maze[r][c]) return;
        if (r == maze.length - 1 && c == maze[0].length - 1) {
            System.out.println(path);
            return;
        }

        maze[r][c] = false;

        if (r < maze.length - 1) {
            collectPathsInMaze(path + "D", maze, r + 1, c);
        }
        if (c < maze[0].length - 1) {
            collectPathsInMaze(path + "R", maze, r, c + 1);
        }
        if (r > 0) {
            collectPathsInMaze(path + "U", maze, r - 1, c);
        }
        if (c > 0) {
            collectPathsInMaze(path + "L", maze, r, c - 1);
        }

        maze[r][c] = true;
    }

    public static void printPath(String path, boolean[][] maze, int[][] travelledPath, int count, int r, int c) {
        if (!maze[r][c]) return;
        travelledPath[r][c] = count;
        if (r == maze.length - 1 && c == maze[0].length - 1) {
            for (int[] row : travelledPath) {
                System.out.println(Arrays.toString(row));
            }
            System.out.println(path);
            System.out.println(" - - - ");
            return;
        }

        maze[r][c] = false;


        if (r < maze.length - 1) {
            printPath(path + "D", maze, travelledPath, count + 1, r + 1, c);
        }
        if (c < maze[0].length - 1) {
            printPath(path + "R", maze, travelledPath, count + 1, r, c + 1);
        }
        if (r > 0) {
            printPath(path + "U", maze, travelledPath, count + 1, r - 1, c);
        }
        if (c > 0) {
            printPath(path + "L", maze, travelledPath, count + 1, r, c - 1);
        }

        maze[r][c] = true;
        travelledPath[r][c] = 0;
    }

    public static void main(String[] args) {
        int r = 3;
        int c = 3;
        printPaths("", r, c);
        List<String> result = collectPaths("", r, c);
        System.out.println(result);
        boolean[][] maze = {
                {true, true, true},
                {true, true, true},
                {true, true, true}
        };
        collectPathsInMaze("", maze, 0, 0);

        int[][] travelledPath = new int[3][3];
        System.out.println();
        printPath("", maze, travelledPath, 1, 0, 0);
    }
}
