public interface RoundListener
{
    void onFirstPlayerDrew(Player player, Hand hand, int total, int score, int target);     // Called in Round after the first player is scored so the second plauer can know what happened
}