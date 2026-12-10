public final class PlayerRecord
{
    private final String name;
    private final DynamicArray<MatchRecord> history = new DynamicArray<>();
    private int wins = 0;
    private int losses = 0;
    private int draws = 0;

    // A player's career history
    public PlayerRecord(String name)
    {
        if (name == null || name.trim().isEmpty())
        {
            throw new IllegalArgumentException("Name must not be empty");
        }

        this.name = name.trim();
    }

    // Stores a match and updates the win, loss, or draw count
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

    // Accessor method
    public String getName()
    {
        return name;
    }

    // Accessor method
    public int getWins()
    {
        return wins;
    }

    // Accessor method
    public int getLosses()
    {
        return losses;
    }

    // Accessor method
    public int getDraws()
    {
        return draws;
    }

    // History length
    public int getMatchesPlayed()
    {
        return history.size();
    }

    // Returns a particular match
    public MatchRecord getMatch(int index)
    {
        return history.get(index);
    }
}
