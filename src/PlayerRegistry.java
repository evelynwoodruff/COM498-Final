// Stores all player records
public final class PlayerRegistry
{
    private final DynamicArray<PlayerRecord> records = new DynamicArray<>();

    // Returns the player count
    public int size()
    {
        return records.size();
    }

    // Performs a case-insensitive linear search and returns null if there's no match
    public PlayerRecord find(String name)
    {
        if (name == null)
        {
            return null;
        }

        String wanted = name.trim();
        for (int i = 0; i < records.size(); i++)
        {
            if (records.get(i).getName().equalsIgnoreCase(wanted))
            {
                return records.get(i);
            }
        }

        return null;
    }

    // Returns the existing record or adds a new one
    public PlayerRecord getOrCreate(String name)
    {
        PlayerRecord existing = find(name);
        if (existing != null)
        {
            return existing;
        }

        PlayerRecord created = new PlayerRecord(name); // Rejects empty names
        records.add(created);
        return created;
    }

    // Adds a finished match to both players' histories, and rejects the same player twice
    public void recordMatch(String nameA, int scoreA, String nameB, int scoreB)
    {
        if (nameA == null || nameB == null || nameA.trim().equalsIgnoreCase(nameB.trim()))
        {
            throw new IllegalArgumentException("A match needs two different players");
        }

        PlayerRecord a = getOrCreate(nameA);
        PlayerRecord b = getOrCreate(nameB);
        a.addMatch(new MatchRecord(b.getName(), scoreA, scoreB));
        b.addMatch(new MatchRecord(a.getName(), scoreB, scoreA));
    }

    // Copies the records and sorts the copy with insertion sort, so the registry order is unchanged
    public PlayerRecord[] getLeaderboard()
    {
        int n = records.size();
        PlayerRecord[] ranked = new PlayerRecord[n];
        for (int i = 0; i < n; i++)
        {
            ranked[i] = records.get(i);
        }

        for (int i = 1; i < n; i++)
        {
            PlayerRecord current = ranked[i];
            int j = i - 1;
            while (j >= 0 && ranksAbove(current, ranked[j]))
            {
                ranked[j + 1] = ranked[j];
                j--;
            }
            ranked[j + 1] = current;
        }
        return ranked;
    }

    // Ranking rule: more wins, then fewer matches played, then name
    static boolean ranksAbove(PlayerRecord x, PlayerRecord y)
    {
        if (x.getWins() != y.getWins())
        {
            return x.getWins() > y.getWins();
        }
        if (x.getMatchesPlayed() != y.getMatchesPlayed())
        {
            return x.getMatchesPlayed() < y.getMatchesPlayed();
        }
        return x.getName().compareToIgnoreCase(y.getName()) < 0;
    }
}
