public final class ScoreCalculator
{
    private ScoreCalculator()
    {
        // Static utility class
    }

    // Under the target scores the gap, over scores the gap times the multiplier, and an exact hit scores the bonus
    public static int score (int total, int target, RuleConfig config)
    {
        if (total == target)
        {
            return config.perfectHitBonus;
        }

        if (total < target)
        {
            return target - total;
        }

        return config.overshootMultiplier * (total - target);
    }
}
