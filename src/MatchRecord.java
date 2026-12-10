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

    public String getOpponentName()
    {
        return opponentName;
    }

    public int getOwnScore()
    {
        return ownScore;
    }

    public int getOpponentScore()
    {
        return opponentScore;
    }

    public Outcome getOutcome()
    {
        return outcome;
    }

    @Override
    public String toString()
    {
        return "vs " + opponentName + ": " + ownScore + " - " + opponentScore + " (" + outcome + ")";
    }
}
