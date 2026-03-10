import java.util.*;

public class Menu {
    // ANSI colors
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

    
    // Game data
    private String player1Name;
    private String player2Name;
    private String map1name = "The Shell Islands";
    private String map2name = "The Frostspire Bay";
    private String usedMap;


    // Utilities
    Scanner scanner = new Scanner(System.in);
    Random r = new Random();

    public void start() {
        printOpening();
        showMainMenu();
    }

    public void printOpening() {
        System.out.println(RESET);
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println(CYAN + """
                     █████████  ████                     █████                                 
                    ███▒▒▒▒▒███▒▒███                    ▒▒███                                  
                   ███     ▒▒▒  ▒███   ██████   ██████   ▒███ █████  █████                     
                  ▒███          ▒███  ███▒▒███ ▒▒▒▒▒███  ▒███▒▒███  ███▒▒                      
                  ▒███          ▒███ ▒███ ▒███  ███████  ▒██████▒  ▒▒█████                     
                  ▒▒███     ███ ▒███ ▒███ ▒███ ███▒▒███  ▒███▒▒███  ▒▒▒▒███                    
                   ▒▒█████████  █████▒▒██████ ▒▒████████ ████ █████ ██████                     
                    ▒▒▒▒▒▒▒▒▒  ▒▒▒▒▒  ▒▒▒▒▒▒   ▒▒▒▒▒▒▒▒ ▒▒▒▒ ▒▒▒▒▒ ▒▒▒▒▒▒                      
                                                                                               
                                                                                               
                                                                                               
   ███ ███████████ █████                    █████████                                     ███  
  ███ ▒█▒▒▒███▒▒▒█▒▒███                    ███▒▒▒▒▒███                                   ▒▒███ 
 ███  ▒   ▒███  ▒  ▒███████    ██████     ███     ▒▒▒   ██████   █████████████    ██████  ▒▒███
▒███      ▒███     ▒███▒▒███  ███▒▒███   ▒███          ▒▒▒▒▒███ ▒▒███▒▒███▒▒███  ███▒▒███  ▒███
▒███      ▒███     ▒███ ▒███ ▒███████    ▒███    █████  ███████  ▒███ ▒███ ▒███ ▒███████   ▒███
▒▒███     ▒███     ▒███ ▒███ ▒███▒▒▒     ▒▒███  ▒▒███  ███▒▒███  ▒███ ▒███ ▒███ ▒███▒▒▒    ███ 
 ▒▒███    █████    ████ █████▒▒██████     ▒▒█████████ ▒▒████████ █████▒███ █████▒▒██████  ██▒  
  ▒▒▒    ▒▒▒▒▒    ▒▒▒▒ ▒▒▒▒▒  ▒▒▒▒▒▒       ▒▒▒▒▒▒▒▒▒   ▒▒▒▒▒▒▒▒ ▒▒▒▒▒ ▒▒▒ ▒▒▒▒▒  ▒▒▒▒▒▒  ▒▒▒ 
                                                                                       
                """);
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println(RESET);
    }

    private void showMainMenu() {
        System.out.println("""
╔═══════════════════════════════════════════════════════════╗
║                        Main menu                          ║
║                                                           ║
║  1. New Game                                              ║
║  2. About                                                 ║
║  3. Quit                                                  ║
║                                                           ║
╚═══════════════════════════════════════════════════════════╝
                """);
        System.out.println();
        while (true) {
            System.out.println(DIM + "Choose [1-3]"+ RESET);
            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid choice. Please pick valid option");
                continue;
            }
            if (choice == 1) {
                createNewGame();
                break;
            } else if (choice == 2) {
                showAbout();
                break;
            } else if (choice == 3) {
                quit();
            } else {
                System.out.println("Invalid choice. Please pick valid option");
                continue;
            } 
        }

    }

    private void clearScreen() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    private void createNewGame() {
        playerSetup();
    }

    private void showAbout() {
        clearScreen();
        System.out.println(BOLD + CYAN + """
╔═══════════════════════════════════════════════════════════╗
║                         About                             ║
╚═══════════════════════════════════════════════════════════╝
""" + RESET);

        System.out.println(WHITE + """
  Partisans is a turn-based strategy game for two players,
  inspired by games like The Battle of Polytopia.

  Two factions clash on a procedurally chosen map.
  Capture cities, train units, and crush your enemy.

""" + RESET);

        System.out.println(DIM + """
  ┌─────────────────────────────────────────────────────┐
  │  HOW TO PLAY                                        │
  │                                                     │
  │  • Each turn, move your units across the map        │
  │  • Capture neutral or enemy cities to earn gold     │
  │  • Spend gold to train new units in your cities     │
  │  • Eliminate all enemy units and cities to win      │
  │                                                     │
  │  TERRAIN                                            │
  │  .  Grass   — standard movement                     │
  │  ^  Mountain — +1 defense, costs extra move         │
  │  ~  Water   — impassable (unless naval unit)        │
  │  ♣  Forest  — +1 defense                            │
  │  #  City    — capturable, generates gold            │
  └─────────────────────────────────────────────────────┘
""" + RESET);

        System.out.println(RED + "  Made by Nenah Studio" + RESET);
        System.out.println();
        System.out.print(DIM + "  Press Enter to go back..." + RESET);
        scanner.nextLine();
        clearScreen();
        showMainMenu();
    }

    private void quit() {
        clearScreen();
        System.out.println(RESET);
        System.exit(0);
    }
    private void playerSetup() {
        System.out.println(GREEN + "========= PLAYER 1 =========" + RESET);
        System.out.print("What should be your name? " + GREEN);
        player1Name = scanner.nextLine();
        System.out.println(RESET);

        System.out.println(MAGENTA + "========= PLAYER 2 =========" + RESET);
        System.out.print("What should be your name? " + MAGENTA);
        player2Name = scanner.nextLine();
        System.out.println(RESET);
        pickRandomMap();

        System.out.println("The map is: " + usedMap);
        System.out.println("Start the game: " + player1Name + " VS " + player2Name);
        System.out.println("Confirm? (Y/N)");
        while (true) {
            String yORn = scanner.nextLine().toUpperCase();
            if (yORn.equals("Y")) {
                System.out.println("Starting the game...");
                break;
            } else if (yORn.equals("N")) {
                System.out.println("Game creation aborted.");
                showMainMenu();
                break;
            } else {
                System.out.println("Please choose valid option (Y/N)");
            }
        }

    }

    private void pickRandomMap() {
        int max = 2;
        int min = 1;
        int ranMap = r.nextInt((max - min) + 1) + min;
        if (ranMap == 1) {
            usedMap = map1name;
        } else {
            usedMap = map2name;
        }
    }

}