// Item.java
public class ItemOptions implements Comparable<ItemOptions> {
    private String name;
    private int value;

    // Constructor for Item class
    public ItemOptions(String name, int value) {
        this.name = name;
        this.value = value;
    }

    // Getter and setter methods
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getValue() {
        return value;
    }

    public void setValue(int value) {
        this.value = value;
    }

    // Sort items in descending order by value
    @Override
    public int compareTo(ItemOptions other) {
        return Integer.compare(other.value, this.value);
    }

    // String representation of the Item class
    @Override
    public String toString() {
        return name + " (" + value + ")";
    }
}

