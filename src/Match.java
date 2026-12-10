import java.util.Random;

public final class Match
{
    private final RuleConfig config;
    private final Round round;
    private final Player[] players = new Player[2];
    private final RoundResult[] results;
    private int firstIndex;
    private int target;
    private int roundsPlayed = 0;
    private RoundListener listener;

    // Validates the players, resets their scores, sets the starting target, and picks the first player at random
    public Match(RuleConfig config, Deck deck, Random random, Player a, Player b)
    {
        if (config == null || deck == null || random == null || a == null || b == null)
        {
            throw new IllegalArgumentException("Match arguments must not be null");
        }

        if (a == b || a.getName().equalsIgnoreCase(b.getName()))
        {
            throw new IllegalArgumentException("Players must be distinct");
        }

        this.config = config;
        this.round = new Round(config, deck);
        this.players[0] = a;
        this.players[1] = b;
        this.results = new RoundResult[config.rounds];
        this.target = config.initialTarget;
        this.firstIndex = random.nextBoolean() ? 0 : 1;
        a.resetScore();
        b.resetScore();
    }

    // Passes the listener through Round
    public void setRoundListener(RoundListener listener)
    {
        this.listener = listener;
    }

    // State query
    public boolean isFinished()
    {
        return roundsPlayed >= config.rounds;
    }

    // State query
    public int getTarget()
    {
        return target;
    }

    // State query
    public int getRoundsPlayed()
    {
        return roundsPlayed;
    }

    // State query
    public int getTotalRounds()
    {
        return config.rounds;
    }

    // getNextFirstPlayer and getNextSecondPlayer say who plays first and second next
    public Player getNextFirstPlayer()
    {
        return players[firstIndex];
    }

    public Player getNextSecondPlayer()
    {
        return players[1 - firstIndex];
    }

    // Plays a round, adds the scores, applies the target change and swaps who goes first
    public RoundResult playNextRound()
    {
        if (isFinished())
        {
            throw new IllegalStateException("Match is already finished");
        }

        Player first = players[firstIndex];
        Player second = players[1 - firstIndex];
        RoundResult result = round.play(first, second, target, listener);

        first.addScore(result.firstScore);
        second.addScore(result.secondScore);
        results[roundsPlayed++] = result;

        target = nextTarget(result);
        firstIndex = 1 - firstIndex;
        return result;
    }

    // Applies +5 if both undershot, -5 if both overshoot, otherwise no change
    private int nextTarget(RoundResult result)
    {
        if (result.bothUndershot())
        {
            return target + config.undershootShift;
        }

        if (result.bothOvershot())
        {
            return target + config.overshootShift;
        }

        return target;
    }

    // Returns a stores round result
    public RoundResult getResult(int roundIndex)
    {
        if (roundIndex < 0 || roundIndex >= roundsPlayed)
        {
            throw new IndexOutOfBoundsException("No result for round index " + roundIndex);
        }

        return results[roundIndex];
    }

    // Valid only once the match is finished
    public Player getWinner()
    {
        if (!isFinished())
        {
            throw new IllegalStateException("Match is not finished");
        }

        return lowestScore(players[0], players[1]);
    }

    // Valid only once the match is finished
    public boolean isDraw()
    {
        return getWinner() == null;
    }

    // Tie rule
    // Picks the lower total and returns null on a tie.
    static Player lowestScore(Player a, Player b)
    {
        if (a.getTotalScore() < b.getTotalScore())
        {
            return a;
        }
        else if (b.getTotalScore() < a.getTotalScore())
        {
            return b;
        }
        else
        {
            return null;
        }
    }
}
