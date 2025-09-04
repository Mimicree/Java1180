// Character.java
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Character implements Comparable<Character> {
    private String name;
    private int credits;
    private List<ItemOptions> items;

    // Constructor for Character class
    public Character(String name, int credits) {
        this.name = name;
        this.credits = credits;
        this.items = new ArrayList<>();
    }

    // Getter and setter methods
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getCredits() {
        return credits;
    }

    public void setCredits(int credits) {
        this.credits = credits;
    }

    public List<ItemOptions> getItems() {
        return items;
    }

    // Add a new item to the character's item list
    public void addItem(String itemName, int itemValue) {
        items.add(new ItemOptions(itemName, itemValue));
    }

    // Drop an item from the character's item list if it exists
    public boolean dropItem(String itemName) {
        Optional<ItemOptions> itemToDrop = items.stream()
                .filter(item -> item.getName().equals(itemName))
                .findFirst();
        if (itemToDrop.isPresent()) {
            items.remove(itemToDrop.get());
            return true;
        }
        return false;
    }

    // Sell an item to a vendor and increase character's credits
    public boolean sellItemToVendor(String itemName) {
        Optional<ItemOptions> itemToSell = items.stream()
                .filter(item -> item.getName().equals(itemName))
                .findFirst();
        if (itemToSell.isPresent()) {
            items.remove(itemToSell.get());
            credits += itemToSell.get().getValue();
            return true;
        }
        return false;
    }

    // Sell an item to another character and update credits for both characters
    public boolean sellItemToCharacter(String itemName, Character buyer) {
        Optional<ItemOptions> itemToSell = items.stream()
                .filter(item -> item.getName().equals(itemName) && item.getValue() <= buyer.getCredits())
                .findFirst();
        if (itemToSell.isPresent()) {
            items.remove(itemToSell.get());
            buyer.addItem(itemToSell.get().getName(), itemToSell.get().getValue());
            credits += itemToSell.get().getValue();
            buyer.setCredits(buyer.getCredits() - itemToSell.get().getValue());
            return true;
        }
        return false;
    }

    // Sort characters lexicographically by name
    @Override
    public int compareTo(Character other) {
        return this.name.compareTo(other.name);
    }

    // String representation of the Character class
    @Override
    public String toString() {
        return name + " (" + credits + ")";
    }
}

