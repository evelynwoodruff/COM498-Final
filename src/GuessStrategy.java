public interface GuessStrategy
{
    int NO_OPPONENT_GUESS = -1;     // Value passed when you go first. Humans, bots, and tests all plug into it
    int chooseGuess(String playerName, int target, int cardsAvailble, int opponentGuess);       // Returns how many cards to draw
}
