public final class RoundResult
{
    public final int target;
    public final Player first;
    public final Player second;
    public final int firstGuess;
    public final int secondGuess;
    public final Hand firstHand;
    public final Hand secondHand;
    public final int firstTotal;
    public final int secondTotal;
    public final int firstScore;
    public final int secondScore;

    // An immutable record of one round: both hands, totals, and scoers
    public RoundResult(int target, Player first, Player second,
                       int firstGuess, int secondGuess,
                       Hand firstHand, Hand secondHand,
                       int firstTotal, int secondTotal,
                       int firstScore, int secondScore) {
        this.target = target;
        this.first = first;
        this.second = second;
        this.firstGuess = firstGuess;
        this.secondGuess = secondGuess;
        this.firstHand = firstHand;
        this.secondHand = secondHand;
        this.firstTotal = firstTotal;
        this.secondTotal = secondTotal;
        this.firstScore = firstScore;
        this.secondScore = secondScore;
    }

    // Returns the lower-scoring player, or null on a tie
    public Player winner()
    {
        if (firstScore < secondScore)
        {
            return first;
        }

        if (secondScore < firstScore)
        {
            return second;
        }

        return null; // Returns null for a tie
    }

    // bothUndershot and bothOvershot drive the target change. A perfect hit counts as neither
    public boolean bothUndershot()
    {
        return firstTotal < target && secondTotal < target;
    }

    public boolean bothOvershot()
    {
        return firstTotal > target && secondTotal > target;
    }
}
