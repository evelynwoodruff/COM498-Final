public final class Player
{
    private final String name;
    private final GuessStrategy strategy;
    private int totalScore = 0;

    // One participant in one match. The constructor validates the name and strategy
    public Player(String name, GuessStrategy strategy)
    {
        if (name == null || name.trim().isEmpty())
        {
            throw new IllegalArgumentException("Player name must not be empty");
        }

        if (strategy == null)
        {
            throw new IllegalArgumentException("Strategy must not be nnull");
        }

        this.name = name.trim();
        this.strategy = strategy;
    }

    // Reads what is validated from Player
    public String getName()
    {
        return name;
    }

    // Reads what is validated from Player
    public int getTotalScore()
    {
        return totalScore;
    }

    // Adds a round's score
    public void addScore(int points)
    {
        totalScore += points;
    }

    // Clears the total score for a new match
    public void resetScore()
    {
        totalScore = 0;
    }

    // Hands the decision to the strategy
    public int chooseGuess(int target, int cardsAvailable, int opponentGuess)
    {
        return strategy.chooseGuess(name, target, cardsAvailable, opponentGuess);
    }

    @Override
    public String toString()
    {
        return name;
    }
}
