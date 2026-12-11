import java.util.Arrays;
import java.util.Scanner;

public class MazeExplorer {
    static final int PATH = 0;
    static final int WALL = 1;
    static final int EXIT = 2;
    static int[][] maze = {
            {1, 1, 1, 1, 1, 1, 1},
            {1, 0, 0, 0, 1, 0, 1},
            {1, 0, 1, 0, 1, 0, 1},
            {1, 0, 1, 0, 0, 0, 1},
            {1, 0, 1, 1, 1, 0, 1},
            {1, 0, 0, 0, 0, 2, 1},
            {1, 1, 1, 1, 1, 1, 1}
    };
    public static void main(String[] args) {
        Scanner scanner = new Scanner (System.in) ;
        int playerRow = 1;
        int playerColumn = 1;
        int moves = 0;
        boolean gameOver = false;
        System.out.println("Legend: # wall, . path, E exit, P player ");
        System.out.println("Commands: up, down, left, right, exit");
        while (!gameOver) {
            printMaze(playerRow, playerColumn);
            System.out.println("Move: ");
            String command = scanner.nextLine().trim().toLowerCase();
            if ( command.equals("exit")) {
                System.out.println("YOU QUIT THE GAME. SEE YOU NEXT TIME" + moves);
                gameOver = true;
            } else {
                int newRow = playerRow;
                int newColumn = playerColumn;
                boolean commandIsValid = true;
                if (command.equals("up")) {
                    newRow = newRow - 1;
                } else if (command.equals("down")) {
                    newRow = newRow + 1;
                } else if ( command.equals("left")) {
                    newColumn = newColumn - 1;
                } else if (command.equals("right")) {
                    newColumn = newColumn + 1;
                } else {
                    commandIsValid = false;
                }
                if ( !commandIsValid) {
                    System.out.println("Invalid command");
                } else if (!isInsideMaze(newColumn,newRow)) {
                    System.out.println("You can not go outside the maze");
                } else if (maze[newRow][newColumn]== WALL ) {
                    System.out.println("This is the wall.Move rejected");
                } else {
                    playerRow = newRow;
                    playerColumn = newColumn;
                    moves = moves + 1;
                    System.out.println("Player moves one cell " + command);
                    if ( maze[playerRow][playerColumn] == EXIT) {
                        printMaze(playerRow, playerColumn);
                        System.out.println("You reached the exit! YOU WON!! Number of your moves: " + moves);
                        gameOver = true ;
                    }
                }
            }
        }
        scanner.close();
    }
    static boolean isInsideMaze ( int row, int column) {
        boolean rowOK = row >= 0 && row < maze.length;
        boolean columnOK = column >= 0 && column < maze[0].length;
        return  rowOK && columnOK;
    }
    static void printMaze ( int playerRow, int playerColumn) {
        for ( int row = 0; row < maze.length; row++ ) {
            for ( int column = 0; column < maze[row].length; column ++ ) {
                if ( row == playerRow && column == playerColumn) {
                    System.out.print("P ");
                } else if (maze[row][column] == WALL) {
                    System.out.print("# ");
                } else if ( maze[row][column] == EXIT) {
                    System.out.print("E ");
                } else {
                    System.out.print(". ");
                }
            }
            System.out.println();
        }
        System.out.println();
    }
}