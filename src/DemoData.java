public final class DemoData
{
    private DemoData()
    {
        // static utility
    }

    // Records six made-up matches among 3 placeholder bots
    public static void seed(PlayerRegistry registry)
    {
        // Lower score wins each match
        registry.recordMatch("BotPLayer3", 8, "BotPlayer7", 10);
        registry.recordMatch("BotPlayer3", 12, "BotPlayer10", 9);
        registry.recordMatch("BotPlayer7", 15, "Bot Player10", 30);
        registry.recordMatch("BotPlayer3", 5, "BotPlayer7", 11);
        registry.recordMatch("BotPlayer10", 7, "BotPlayer7", 19);
        registry.recordMatch("BotPlayer3", 9, "BotPlayer10", 14);
    }
}
