import java.util.*;

public class GameMap {
    public static void main(String[] args) {
        String rgb = "\u001B[38;2;205;200;50m";   // foreground RGB
        String bg  = "\u001B[48;2;30;30;30m";     // background RGB
        String reset = "\u001B[0m";
        System.out.println(rgb + "text" + reset);
        /*
        // Example 2D Map (0 = Grass, 1 = Wall, 2 = Water)
        int[][] map = {
            {0, 0, 0, 2, 0},
            {0, 0, 0, 2, 0},
            {0, 0, 2, 2, 0},
            {0, 0, 2, 0, 0}
        };

        for (int[] row : map) {
            for (int tile : row) {
                if (tile == 1) System.out.print(getTile('#', "37", "47")); // Wall
                if (tile == 0) System.out.print(getTile('"', "97", "42")); // Grass
                if (tile == 2) System.out.print(getTile('~', "37", "44")); // Water
            }
            System.out.println(); // New line after each row
        }*/
        Scanner scanner = new Scanner(System.in);
        scanner.nextLine();
       
    }

    public static String getTile(char icon, String fg, String bg) {
        return "\u001B[" + fg + ";" + bg + "m" + icon + "\u001B[0m";
    }
}