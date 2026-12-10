public final class DynamicArray<T>
{
    private static final int INITIAL_CAPACITY = 8;
    private Object[] items = new Object[INITIAL_CAPACITY];
    private int size = 0;

    // Doubles the array when its full and rejects null
    public void add (T item)
    {
        if (item == null)
        {
            throw new IllegalArgumentException("Item must not be null");
        }

        if (size == items.length)
        {
            Object[] bigger = new Object[items.length * 2];
            System.arraycopy(items, 0, bigger, 0, size);
            items = bigger;
        }

        items[size++] = item;
    }

    // Reads an item and checks for bounds
    @SuppressWarnings("unchecked")
    public T get(int index)
    {
        if (index < 0 || index >= size)
        {
            throw new IndexOutOfBoundsException("Index " + index + ", size " + size);
        }

        return (T) items[index];
    }

    // Returns the item count
    public int size()
    {
        return size;
    }
}
