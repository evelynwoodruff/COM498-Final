public final class RuleConfig
{
    public static final char ASSIGNED_VARIANT = 'B'; // Variant assigned to my student ID

    public final char variant;
    public final int rounds;
    public final int initialTarget;
    public final int overshootMultiplier;
    public final int perfectHitBonus;
    public final int undershootShift;
    public final int overshootShift;
    public final int simFirstMinCards;
    public final int simFirstMaxCards;
    public final int simSecondOffset;

    // Holds every variant number in one place
    private RuleConfig (char variant, int rounds, int initialTarget, int overshootMultiplier, int perfectHitBonus, int undershootShift, int overshootShift, int simFirstMinCards, int simFirstMaxCards, int simSecondOffset)
    {
        this.variant = variant;
        this.rounds = rounds;
        this.initialTarget = initialTarget;
        this.overshootMultiplier = overshootMultiplier;
        this.perfectHitBonus = perfectHitBonus;
        this.undershootShift = undershootShift;
        this.overshootShift = overshootShift;
        this.simFirstMinCards = simFirstMinCards;
        this.simFirstMaxCards = simFirstMaxCards;
        this.simSecondOffset = simSecondOffset;
    }

    // Returns the config for your variant
    public static RuleConfig assigned()
    {
        return forVariant(ASSIGNED_VARIANT);
    }

    // Builds the config for A, B, C, or D, and throws on anything else
    public static RuleConfig forVariant(char variant)
    {
        switch (Character.toUpperCase(variant))
        {
            case 'A': return new RuleConfig('A', 5, 38, 3, -4, 4, -4, 2, 6, 1);
            case 'B': return new RuleConfig('B', 4, 42, 2, -6, 5, -5, 3, 7, 1);
            case 'C': return new RuleConfig('C', 5, 36, 2, -4, 4, -4, 2, 6, 2);
            case 'D': return new RuleConfig('D', 5, 40, 3, -5, 5, -5, 3, 7, 1);
            default:
                throw new IllegalArgumentException("Unknown variant: " + variant);
        }
    }

    // Gives a one-line summary
    @Override
    public String toString()
    {
        return "Variant " + variant + " [rounds = " + rounds + ", target = " + initialTarget + ", penalty x" + overshootMultiplier + ", perfect " + perfectHitBonus + ", shifts " + undershootShift + "/" + overshootShift + "]";
    }
}
