public final class MatchRecord
{
    public enum Outcome
    {
        WIN, LOSS, DRAW
    }

    private final String opponentName;
    private final int ownScore;
    private final int opponentScore;
    private final Outcome outcome;

    // Works out the outcome from the scores (lower wins)
    public MatchRecord (String opponentName, int ownScore, int opponentScore)
    {
        if (opponentName == null || opponentName.trim().isEmpty())
        {
            throw new IllegalArgumentException("Opponent name must not me empty");
        }

        this.opponentName = opponentName;
        this.ownScore = ownScore;
        this.opponentScore = opponentScore;

        if (ownScore < opponentScore)
        {
            this.outcome = Outcome.WIN;
        }

        else if (ownScore > opponentScore)
        {
            this.outcome = Outcome.LOSS;
        }

        else
        {
            this.outcome = Outcome.DRAW;
        }
    }

    // Accessor method
    public String getOpponentName()
    {
        return opponentName;
    }

    // Accessor method
    public int getOwnScore()
    {
        return ownScore;
    }

    // Accessor method
    public int getOpponentScore()
    {
        return opponentScore;
    }

    // Accessor method
    public Outcome getOutcome()
    {
        return outcome;
    }

    // Returns a string representation of the match record
    @Override
    public String toString()
    {
        return "vs " + opponentName + ": " + ownScore + " - " + opponentScore + " (" + outcome + ")";
    }
}
