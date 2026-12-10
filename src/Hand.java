// The cards drawn in one round
public final class Hand
{
    private static final int INITIAL_CAPACITY = 8;
    private Card[] cards = new Card[INITIAL_CAPACITY];
    private int size = 0;

    // Appends a card, doubling the array when it's full
    public void add (Card card)
    {
        if (card == null)
        {
            throw new IllegalArgumentException("Card must not be null");
        }

        if (size == cards.length)
        {
            Card[] bigger = new Card[cards.length * 2];
            System.arraycopy(cards, 0, bigger, 0, size);
            cards = bigger;
        }

        cards[size++] = card;
    }

    // Reads the hand
    public int size()
    {
        return size;
    }

    // Reads the hand and checks bounds
    public Card get(int index)
    {
        if (index < 0 || index >= size)
        {
            throw new IndexOutOfBoundsException("Index " + index + ", size " + size);
        }

        return cards[index];
    }

    // Counts the aces
    public int countAces()
    {
        int aces = 0;
        for (int i = 0; i < size; i++)
        {
            if (cards[i].isAce())
            {
                aces++;
            }
        }

        return aces;
    }

    // Totals the hand with every Ace as 11
    public int totalAcesHigh()
    {
        int total = 0;

        for (int i = 0; i < size; i++)
        {
            total += cards[i].getValue();
        }

        return total;
    }

    // Tries every mix of 11s and 1s and keeps the total closest to the target, preferring the lower total on a tie
    public int bestTotal(int target)
    {
        int aces = countAces();
        int nonAceTotal = totalAcesHigh() - 11 * aces;
        int bestTotal = 0;
        int bestDiff = Integer.MAX_VALUE;

        for (int high = aces; high >= 0; high--)
        {
            int total = nonAceTotal + 11 * high + (aces - high);
            int diff = Math.abs(total - target);

            if (diff < bestDiff || (diff == bestDiff && total < bestTotal))
            {
                bestDiff = diff;
                bestTotal = total;
            }
        }

        return bestTotal;
    }

    // Prints the cards separated by spaces
    @Override
    public String toString()
    {
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < size; i++)
        {
            if (i > 0)
            {
                sb.append(" ");
            }

            sb.append(cards[i]);
        }

        return sb.toString();
    }
}
