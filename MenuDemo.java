import java.util.Scanner;

/**
 * Menu.java
 * Handles all screens, navigation and setup before/after the game.
 * Uses ANSI escape codes for color and box-drawing chars for borders.
 */
public class MenuDemo {

    // ─── ANSI colors ────────────────────────────────────────────────────────────
    static final String RESET  = "\033[0m";
    static final String BOLD   = "\033[1m";
    static final String DIM    = "\033[2m";
    static final String RED    = "\033[31m";
    static final String GREEN  = "\033[32m";
    static final String YELLOW = "\033[33m";
    static final String BLUE   = "\033[34m";
    static final String MAGENTA= "\033[35m";
    static final String CYAN   = "\033[36m";
    static final String WHITE  = "\033[37m";
    static final String BG_BLACK = "\033[40m";

    private final Scanner scanner = new Scanner(System.in);

    // Populated during setup, passed to Game
    private String player1Name;
    private String player2Name;
    private int    player1Faction; // 1=Redstone 2=Tidewatcher 3=Irongrove
    private int    player2Faction;
    private int    selectedMap;    // 1=Highlands 2=Islands 3=Badlands

    // ─── Entry point ────────────────────────────────────────────────────────────

    /** Boot the menu system. Called from Main.java */
    public void start() {
        showMainMenu();
    }

    // ─── Screens ────────────────────────────────────────────────────────────────

    /** Main menu loop — stays here until user picks an option */
    private void showMainMenu() {
        while (true) {
            clearScreen();
            printTitle();
            System.out.println();
            printBoxTop(37);
            printBoxRow("  1.  " + BOLD + "New Game"  + RESET + "                    ", 37);
            printBoxRow("  2.  " + BOLD + "Load Game" + RESET + "                   ", 37);
            printBoxRow("  3.  " + BOLD + "Leaderboard" + RESET + "                 ", 37);
            printBoxRow("  4.  " + BOLD + "Quit"      + RESET + "                       ", 37);
            printBoxBottom(37);
            System.out.println();
            System.out.print(DIM + "  Choose [1-4]: " + RESET);

            int choice = readInt(1, 4);
            switch (choice) {
                case 1 -> { showNewGameSetup(); return; }
                case 2 -> showLoadGame();
                case 3 -> showLeaderboard();
                case 4 -> { showQuit(); return; }
            }
        }
    }

    /** Multi-step new game setup flow */
    private void showNewGameSetup() {
        clearScreen();
        printSectionHeader("NEW GAME SETUP");

        player1Name    = askPlayerName(1);
        player1Faction = askFaction(1);
        clearScreen();
        printSectionHeader("NEW GAME SETUP");
        player2Name    = askPlayerName(2);
        player2Faction = askFaction(2);
        selectedMap    = askMap();

        showCountdown();

        // TODO: pass data into Game and start it
        // Game game = new Game(player1Name, player1Faction, player2Name, player2Faction, selectedMap);
        // game.start();
        // After game ends:
        // showGameOver(game.getWinner());
    }

    /** Load game screen — lists save slots from FileManager */
    private void showLoadGame() {
        clearScreen();
        printSectionHeader("LOAD GAME");

        // TODO: replace with real saves from FileManager.readSaveSlots()
        String[] saves = {
            "1.  Alice vs Bob      — Turn 14  (Highlands)",
            "2.  Carol vs Dave     — Turn 3   (Islands)",
            "3.  [empty]",
        };

        printBoxTop(47);
        for (String save : saves) {
            printBoxRow("  " + save + "  ", 47);
        }
        printBoxRow("", 47);
        printBoxRow("  0.  Back to main menu  ", 47);
        printBoxBottom(47);

        System.out.println();
        System.out.print(DIM + "  Choose slot [0-2]: " + RESET);
        int choice = readInt(0, 2);
        if (choice == 0) return;

        System.out.println(CYAN + "\n  Loading save " + choice + "..." + RESET);
        pause(1000);
        // TODO: FileManager.loadGame(choice) → new Game(...).start()
    }

    /** Leaderboard screen — reads from leaderboard.csv via FileManager */
    private void showLeaderboard() {
        clearScreen();
        printSectionHeader("LEADERBOARD");

        // TODO: replace with FileManager.readLeaderboard()
        String[][] rows = {
            {"1.", "Alice",  "1240", "18 turns"},
            {"2.", "Bob",    " 980", "22 turns"},
            {"3.", "Carol",  " 750", "30 turns"},
            {"4.", "Dave",   " 610", "41 turns"},
            {"5.", "Eve",    " 400", "55 turns"},
        };

        printBoxTop(47);
        printBoxRow(BOLD + "  #    Name          Score    Duration  " + RESET, 47);
        printBoxDivider(47);
        for (String[] row : rows) {
            String line = String.format("  %-4s %-14s %-8s %-10s", row[0], row[1], row[2], row[3]);
            printBoxRow(line, 47);
        }
        printBoxBottom(47);

        System.out.println();
        pressEnterToContinue();
    }

    /** Winner screen shown after a game ends */
    public void showGameOver(String winnerName) {
        clearScreen();
        System.out.println();
        System.out.println(BOLD + YELLOW +
            "  ╔══════════════════════════════════════╗\n" +
            "  ║          ★  VICTORY  ★               ║\n" +
            "  ╚══════════════════════════════════════╝" + RESET);
        System.out.println();
        System.out.println("  " + BOLD + winnerName + RESET + " has conquered the realm!");
        System.out.println();
        pressEnterToContinue();
        showMainMenu();
    }

    /** Quit confirmation */
    private void showQuit() {
        clearScreen();
        System.out.println();
        System.out.println(DIM + "  Thanks for playing. Goodbye.\n" + RESET);
        System.exit(0);
    }

    // ─── Setup steps ────────────────────────────────────────────────────────────

    /** Ask for a player's name. Returns trimmed non-empty string. */
    private String askPlayerName(int playerNumber) {
        String color = playerNumber == 1 ? CYAN : RED;
        System.out.println();
        System.out.println(color + BOLD + "  [ PLAYER " + playerNumber + " ]" + RESET);
        System.out.print("  Enter your name: ");
        String name = scanner.nextLine().trim();
        while (name.isEmpty()) {
            System.out.print(DIM + "  Name can't be empty. Try again: " + RESET);
            name = scanner.nextLine().trim();
        }
        return name;
    }

    /** Faction selection screen for one player. Returns 1–3. */
    private int askFaction(int playerNumber) {
        System.out.println();
        System.out.println(BOLD + "  Choose a faction:" + RESET);
        System.out.println();
        System.out.println("  1.  " + RED    + BOLD + "Redstone Clan"  + RESET + "   — stronger attack units");
        System.out.println("  2.  " + BLUE   + BOLD + "Tidewatcher"    + RESET + "    — can cross water tiles");
        System.out.println("  3.  " + GREEN  + BOLD + "Irongrove"      + RESET + "      — +2 income per city");
        System.out.println();
        System.out.print(DIM + "  Choose [1-3]: " + RESET);
        return readInt(1, 3);
    }

    /** Map selection screen. Returns 1–3. */
    private int askMap() {
        clearScreen();
        printSectionHeader("SELECT MAP");
        System.out.println();
        System.out.println("  1.  " + GREEN + BOLD + "Highlands"  + RESET + "   12×10  — balanced, 2 cities each");
        System.out.println("  2.  " + BLUE  + BOLD + "Islands"    + RESET + "   14×10  — water-heavy, naval paths");
        System.out.println("  3.  " + WHITE + BOLD + "Badlands"   + RESET + "   10×10  — mountains, tight fights");
        System.out.println();
        System.out.print(DIM + "  Choose [1-3]: " + RESET);
        return readInt(1, 3);
    }

    /** 3-second countdown before the game starts */
    private void showCountdown() {
        clearScreen();
        String[] counts = {"3", "2", "1", "GO!"};
        for (String c : counts) {
            clearScreen();
            System.out.println();
            System.out.println(BOLD + YELLOW + "          " + c + RESET);
            pause(700);
        }
    }

    // ─── UI helpers ─────────────────────────────────────────────────────────────

    /** Clears the terminal screen using ANSI escape */
    private void clearScreen() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    /** Prints the big ASCII title banner */
    private void printTitle() {
        System.out.println(BOLD + YELLOW);
        System.out.println("  ██████╗  ██████╗ ██╗  ██╗   ██╗ ████████╗ ██████╗ ██████╗ ██╗ █████╗ ");
        System.out.println("  ██╔══██╗██╔═══██╗██║  ╚██╗ ██╔╝ ╚══██╔══╝██╔═══██╗██╔══██╗██║██╔══██╗");
        System.out.println("  ██████╔╝██║   ██║██║   ╚████╔╝     ██║   ██║   ██║██████╔╝██║███████║");
        System.out.println("  ██╔═══╝ ██║   ██║██║    ╚██╔╝      ██║   ██║   ██║██╔═══╝ ██║██╔══██║");
        System.out.println("  ██║     ╚██████╔╝███████╗██║        ██║   ╚██████╔╝██║     ██║██║  ██║");
        System.out.println("  ╚═╝      ╚═════╝ ╚══════╝╚═╝        ╚═╝    ╚═════╝ ╚═╝     ╚═╝╚═╝  ╚═╝");
        System.out.println("                              " + DIM + "W  A  R  S" + RESET);
        System.out.println(RESET);
    }

    /** Prints a colored section header */
    private void printSectionHeader(String title) {
        System.out.println();
        System.out.println(BOLD + CYAN + "  ══  " + title + "  ══" + RESET);
        System.out.println();
    }

    /** Top border of a box */
    private void printBoxTop(int width) {
        System.out.println(DIM + "  ╔" + "═".repeat(width) + "╗" + RESET);
    }

    /** Bottom border of a box */
    private void printBoxBottom(int width) {
        System.out.println(DIM + "  ╚" + "═".repeat(width) + "╝" + RESET);
    }

    /** A horizontal divider inside a box */
    private void printBoxDivider(int width) {
        System.out.println(DIM + "  ╠" + "─".repeat(width) + "╣" + RESET);
    }

    /** A single row inside a box. Content should be (width) chars wide. */
    private void printBoxRow(String content, int width) {
        // Pad or trim content to fit width (strip ANSI for length calc)
        int visibleLen = stripAnsi(content).length();
        int padding = Math.max(0, width - visibleLen);
        System.out.println(DIM + "  ║" + RESET + content + " ".repeat(padding) + DIM + "║" + RESET);
    }

    /** Strips ANSI codes to calculate visible string length */
    private String stripAnsi(String s) {
        return s.replaceAll("\033\\[[;\\d]*m", "");
    }

    /** Waits for the user to press Enter */
    private void pressEnterToContinue() {
        System.out.print(DIM + "  Press Enter to continue..." + RESET);
        scanner.nextLine();
    }

    /** Pauses execution for ms milliseconds */
    private void pause(int ms) {
        try { Thread.sleep(ms); } catch (InterruptedException ignored) {}
    }

    /** Reads an integer in [min, max]. Loops until valid input given. */
    private int readInt(int min, int max) {
        while (true) {
            try {
                int val = Integer.parseInt(scanner.nextLine().trim());
                if (val >= min && val <= max) return val;
            } catch (NumberFormatException ignored) {}
            System.out.print(DIM + "  Invalid. Choose [" + min + "-" + max + "]: " + RESET);
        }
    }

    // ─── Getters (used by Game to retrieve setup choices) ───────────────────────

    public String getPlayer1Name()    { return player1Name; }
    public String getPlayer2Name()    { return player2Name; }
    public int    getPlayer1Faction() { return player1Faction; }
    public int    getPlayer2Faction() { return player2Faction; }
    public int    getSelectedMap()    { return selectedMap; }
}