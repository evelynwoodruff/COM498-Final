import java.io.PrintStream;
import java.util.NoSuchElementException;
import java.util.Random;
import java.util.Scanner;

public final class ConsoleApp
{
    private static final int OPTION_PlAY = 1;
    private static final int OPTION_LEADERBOARD = 2;
    private static final int OPTION_SEARCH = 3;
    private static final int OPTION_EXIT = 4;

    private final Scanner in;
    private final PrintStream out;
    private final RuleConfig config;
    private final PlayerRegistry registry;
    private final Random random;

    // Stores the input, output, config, registry, and random source
    public ConsoleApp(Scanner in, PrintStream out, RuleConfig config, PlayerRegistry registry, Random random)
    {
        if (in == null || out == null || config == null || registry == null || random == null)
        {
            throw new IllegalArgumentException("ConsoleApp arguments must not be null");
        }

        this.in = in;
        this.out = out;
        this.config = config;
        this.registry = registry;
        this.random = random;
    }

    // Loops: show the menu, read a choice, act on it. Exits cleanly if input ends
    public void run()
    {
        try
        {
            boolean running = true;
            while (running)
            {
                printMenu();
                switch (readMenuChoice())
                {
                    case OPTION_PlAY:
                        playMatch();
                        break;
                    case OPTION_LEADERBOARD:
                        showLeaderboard();
                        break;
                    case OPTION_SEARCH:
                        searchHistory();
                        break;
                    case OPTION_EXIT:
                        out.println("Goodbye!");
                        running = false;
                        break;
                    default:
                        break;  // readMenuChoice only returns 1-4
                }
            }
        }

        catch (NoSuchElementException e)
        {
            // Input steam ended (i.e. piped input ran out): leave quietly
            out.println();
            out.println("Input closed - exiting.");
        }
    }

    // Menu
    // printMenu and readManuChoices show the options and validate the choice
    private void printMenu()
    {
        out.println();
        out.println("=== PAYLOAD PURSUIT (Variant " + config.variant + ") ===");
        out.println("1. Play Match");
        out.println("2. View Leaderboard");
        out.println("3. Search Player History");
        out.println("4. Exit");
    }

    private int readMenuChoice()
    {
        while (true)
        {
            out.print("Choose an option: ");
            String line = in.nextLine().trim();

            try
            {
                int choice = Integer.parseInt(line);
                if (choice >= OPTION_PlAY && choice <= OPTION_EXIT)
                {
                    return choice;
                }
            }

            catch (NumberFormatException e)
            {
                // fall through to message in next line
            }

            out.println("Please enter a number between " + OPTION_PlAY + " and " + OPTION_EXIT + ".");
        }
    }

    // Sets up the players, runs the rounds, prints results and saves the match to the registry
    private void playMatch()
    {
        out.println();
        out.println(config.rounds + " rounds, starting target " + config.initialTarget + ". Lowest total score wins.");

        String name1 = readPlayerName("Player 1", null);
        String name2 = readPlayerName("Player 2", name1);
        Player p1 = new Player(name1, new ConsoleGuessStrategy(in, out));
        Player p2 = new Player(name2, new ConsoleGuessStrategy(in, out));

        Match match  = new Match(config, new Deck(random), random, p1, p2);
        match.setRoundListener(this::showOutcome);   // called mid-round with the first player's result

        while (!match.isFinished())
        {
            int oldTarget = match.getTarget();
            out.println();
            out.println("--- Round " + (match.getRoundsPlayed() + 1) + "  of " + match.getTotalRounds() + " ---" );

            RoundResult r = match.playNextRound();

            showOutcome(r.second, r.secondHand, r.secondTotal, r.secondScore, r.target);
            if (r.winner() == null)
            {
                out.println("Round result: tied");
            }

            else
            {
                out.println("Round winner: " + r.winner().getName());
            }

            out.println("Running totals: " + p1.getName() + " " + p1.getTotalScore() + ", " + p2.getName() + " " + p2.getTotalScore());

            if (!match.isFinished() && match.getTarget() != oldTarget)
            {
                out.println("Target changes to " + match.getTarget() + " for the next round");
            }
        }

        out.println();
        out.println("=== MATCH COMPLETE ===");
        out.println(p1.getName() + ": " + p1.getTotalScore());
        out.println(p2.getName() + ": " + p2.getTotalScore());

        if (match.isDraw())
        {
            out.println("The match is a draw.");
        }

        else
        {
            out.println(match.getWinner().getName() + " wins the match!");
        }

        registry.recordMatch(p1.getName(), p1.getTotalScore(), p2.getName(), p2.getTotalScore());
        out.println("Result saved to the leaderboard.");
    }

    // Validates the name and greets a returning player
    private String readPlayerName(String label, String otherName)
    {
        while (true)
        {
            out.print(label + " name: ");
            String name = in.nextLine().trim();

            if (name.isEmpty())
            {
                out.println("Name cannot be empty");
            }

            else if (otherName != null && name.equalsIgnoreCase(otherName))
            {
                out.println("That name is taken. Please choose a different one");
            }

            else
            {
                PlayerRecord existing = registry.find(name);
                if (existing == null)
                {
                    return name;
                }

                out.println("Welcome back, " + existing.getName() + "! Record: " + existing.getWins() + " wins from " + existing.getMatchesPlayed() + " matches.");
                return existing.getName();
            }
        }
    }

    // Prints a hand, the Ace optimization if it happened, and the score
    private void showOutcome(Player player, Hand hand, int total, int score, int target)
    {
        out.println(player.getName() + " drew: " + hand);
        int acesHigh = hand.totalAcesHigh();
        if (total != acesHigh)
        {
            out.println("  Total " + acesHigh + " -> Ace optimised to " + total);
        }
        else
        {
            out.println("  Total " + total);
        }

        String description;
        if (total == target)
        {
            description = "perfect hit!";
        }
        else if (total > target)
        {
            description = "overshot by " + (total - target);
        }
        else
        {
            description = "under by " + (target - total);
        }
        out.println("  Score: " + score + " (" + description + ")");
    }

    // Prints the ranked table
    private void showLeaderboard()
    {
        PlayerRecord[] ranked = registry.getLeaderboard();
        out.println();

        if (ranked.length == 0)
        {
            out.println("No players yet - play a match first.");
            return;
        }

        out.println("=== LEADERBOARD ===");
        out.printf("%-5s %-20s %6s %8s %8s %6s%n", "Rank", "Player", "Wins", "Played", "Losses", "Draws");

        for (int i = 0; i < ranked.length; i++)
        {
            PlayerRecord p = ranked[i];
            out.printf("%-5d %-20s %6d %8d %8d %6d%n", i + 1, p.getName(),
                    p.getWins(), p.getMatchesPlayed(), p.getLosses(), p.getDraws());
        }
    }

    // Looks a player up and lists their matches
    private void searchHistory()
    {
        out.println();
        out.print("Enter the player name to search for: ");
        String name = in.nextLine().trim();
        PlayerRecord record = registry.find(name);

        if (record == null)
        {
            out.println("No player found called \"" + name + "\".");
            return;
        }

        out.println("Player: " + record.getName());
        out.println("Matches played: " + record.getMatchesPlayed() + " | Wins: " + record.getWins()
                + " | Losses: " + record.getLosses() + " | Draws: " + record.getDraws());

        if (record.getMatchesPlayed() > 0)
        {
            out.println("No matches recorded yet.");
            return;
        }

        for (int i = 0; i < record.getMatchesPlayed(); i++)
        {
            out.println(" " + (i + 1) + ". " + record.getMatch(i));
        }
    }
}
