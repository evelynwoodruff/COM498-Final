public final class PlayerRecord
{
    private final String name;
    private final DynamicArray<MatchRecord> history = new DynamicArray<>();
    private int wins = 0;
    private int losses = 0;
    private int draws = 0;

    public PlayerRecord(String name)
    {
        if (name == null || name.trim().isEmpty())
        {
            throw new IllegalArgumentException("Name must not be empty");
        }

        this.name = name.trim();
    }

    public void addMatch(MatchRecord match)
    {
        if (match == null)
        {
            throw new IllegalArgumentException("Mathc must not be null");
        }

        history.add(match);
        switch (match.getOutcome())
        {
            case WIN:
                wins++;
                break;
            case LOSS:
                losses++;
                break;
            case DRAW:
                draws++;
                break;
        }
    }

    public String getName()
    {
        return name;
    }

    public int getWins()
    {
        return wins;
    }

    public int getLosses()
    {
        return losses;
    }

    public int getDraws()
    {
        return draws;
    }

    public int getMatchesPlayed()
    {
        return history.size();
    }

    public MatchRecord getMatch(int index)
    {
        return history.get(index);
    }
}
