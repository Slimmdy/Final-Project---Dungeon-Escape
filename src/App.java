import java.util.Scanner;
import java.io.File;

public class App {
    public static void main(String[] args) throws Exception {
        boolean gameRunning = true;
        Scanner input = new Scanner(System.in);
        Scanner columnReader = new Scanner(new File("map.txt"));
        int playerX = 0;
        int playerY = 0;
        int mapColumns = columnReader.nextLine().length();
        columnReader.close();
        int mapRows = 0;
        Scanner rowReader = new Scanner(new File("map.txt"));
        for (int i = 1; rowReader.hasNextLine(); i++) {
            mapRows = i;
            rowReader.nextLine();
        }
        rowReader.close();

        String[][] map = new String[mapRows][mapColumns];

        Scanner fileReader = new Scanner(new File("map.txt"));
        mapLoader(mapRows, map, fileReader);
        fileReader.close();
        mapPrint(mapRows, mapColumns, map, playerX, playerY);
        startFinder(mapRows, mapColumns, map, playerX, playerY);

        System.out.print("What is your name?: ");
        String username = input.next();
        input.nextLine();
        System.out.println("Welcome, " + username + "!");

        System.out.print("How many hitpoints?: ");
        int hitpoints = 0;

        for (hitpoints = 0; !(hitpoints >= 1 && hitpoints <= 200);) {
            if (input.hasNextInt()) {
                hitpoints = input.nextInt();
                if (!(hitpoints >= 1 && hitpoints <= 200)) {
                    System.err.println("Invalid, must be integer in the range of 1-200.");
                    input.nextLine();
                    System.out.print("How many hitpoints?: ");
                }
            } else {
                System.err.println("Invalid, must be integer in the range of 1-200.");
                input.nextLine();
                System.out.print("How many hitpoints?: ");
            }
        }
        System.out.println("You have " + hitpoints + " hitpoints.");

        mapPrint(mapRows, mapColumns, map, playerX, playerY);
        System.out.println("Type N to move up, S to move down, W to move left and E to move right.");
        playerX = 1;
        playerY = 1;
        System.out.println("You are at row " + playerX + ", column " + playerY + ".");

        while (gameRunning = true) {
            if (input.nextLine().equalsIgnoreCase("move")) {
                playerMovement(input, map, playerX, playerY, mapRows, mapColumns);
            }
        }

        input.close();
    }

    static void mapPrint(int mapRows, int mapColumns, String[][] map, int playerX, int playerY) {
        for (int row = 0; row < mapRows;) {
            for (int column = 0; column < mapColumns;) {
                System.out.print(map[row][column]);
                column++;
            }
            System.out.println();
            row++;
        }
        System.out.println("\n# wall . floor S start M monster P potion E exit");
        System.out.println("You are at row " + playerY + " , column " + playerX +".");
    }

    static void startFinder(int mapRows, int mapColumns, String[][] map, int playerX, int playerY) {
        for (int row = 0; row < mapRows; ++row) {
            for (int column = 0; column < mapColumns; ++column) {
                if (map[row][column].contains("S")) {
                    System.out.println("You start at row " + row + ", column " + column + ".");
                    playerX = column;
                    playerY = row;
                }
            }
        }
    }

    static void mapLoader(int mapRows, String[][] map, Scanner fileReader) {
        for (int rowLoop = 0; rowLoop < mapRows && fileReader.hasNext();) {
            String[] splitText = fileReader.next().split("");
            map[rowLoop] = splitText;
            rowLoop++;
        }
    }

    static void playerMovement(Scanner input, String[][] map, int playerX, int playerY, int mapRows, int mapColumns) {
        int moving = 1;
        while (moving != 0) {
            if (input.nextLine().equalsIgnoreCase("w") && !map[playerX - 1][playerY].contains("#")) {
                ++playerX;
            }
            if (input.nextLine().equalsIgnoreCase("e") && !map[playerX + 1][playerY].contains("#")) {
                --playerX;
            }
            if (input.nextLine().equalsIgnoreCase("n") && !map[playerX - 1][playerY].contains("#")) {
                ++playerY;
            }
            if (input.nextLine().equalsIgnoreCase("s") && !map[playerX + 1][playerY].contains("#")) {
                --playerY;
            }
            if (input.nextLine().equalsIgnoreCase("q")) {
                moving = 0;
            }
            mapPrint(mapRows, mapColumns, map, playerX, playerY);
            if (!(input.nextLine().equalsIgnoreCase("q") || input.nextLine().equalsIgnoreCase("w")
                || input.nextLine().equalsIgnoreCase("e") || input.nextLine().equalsIgnoreCase("s")
                || input.nextLine().equalsIgnoreCase("n"))) {
                System.err.println("Not a valid command! Must be N, W, E, S, or Q.");
            }
        }
    }
}
