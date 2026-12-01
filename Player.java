import java.util.ArrayList;
import java.util.List;
import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Represents the player, including health, position, navigation, and inventory.
 */
public class Player {

    private int health;
    private int currentRoomID;
    private List<Item> inventory = new ArrayList<>(); 
    private Deque<Integer> navigation = new ArrayDeque<>();

    /**
     * Creates a player with starting health and room position.
     *
     * @param health the starting health
     * @param startingRoomID the starting room identifier
     */
    public Player(int health, int startingRoomID) {
        this.health = health;
        currentRoomID = startingRoomID;
    }
    /**
     * Returns the player's current health.
     *
     * @return the current health
     */
    public int getHealth() {
        return health;
    }
    /**
     * Changes health while keeping it within 0 to 100.
     *
     * @param number the health change
     */
    public void modifyHealth(int number) {
        health = Math.min(100, health + number);
    }

    /**
     * Returns the player's current room identifier.
     *
     * @return the current room identifier
     */
    public int getCurrentRoomID() {
        return currentRoomID;
    }
    /**
     * Clears all previously visited navigation positions.
     */
    public void clearNavigation() {
        navigation.clear();
    }
    /**
     * Moves the player to a room and records the previous room.
     *
     * @param roomID the destination room identifier
     */
    public void moveTo(int roomID) {
        navigation.push(currentRoomID);
        currentRoomID = roomID;
    }
    /**
     * Reports whether the player can backtrack.
     *
     * @return {@code true} if a previous room is available
     */
    public boolean canBacktrack() {
        if (navigation.isEmpty()) {
            return false;
        }
        return true;
        }
    /**
     * Moves the player to the previous room.
     *
     * @return the resulting room identifier
     */
    public int backtrack() {
        if (!canBacktrack()) {
            System.out.println("Cannot backtrack");
            return currentRoomID; 
        }
        currentRoomID = navigation.pop();
        return currentRoomID;
    }
    /**
     * Returns the previous room identifier.
     *
     * @return the previous room identifier
     */
    public int previousRoomID() {
        return navigation.peek(); 
    }

    /**
     * Returns the player's inventory.
     *
     * @return the inventory list
     */
    public List<Item> getInventory() {
        return inventory;
    }
    /**
     * Adds an item to the inventory in alphabetical order.
     *
     * @param item the item to add
     */
    public void addItem(Item item) {
        for (int i = 0; i < inventory.size(); i++) {
            int cmp = inventory.get(i).getName().compareToIgnoreCase(item.getName());
            if (cmp > 0) {
                inventory.add(i, item);
                return;
            }
        }
        inventory.add(item);
    }
    /**
     * Removes an item from the inventory.
     *
     * @param item the item to remove
     */
    public void removeItem(Item item) {
        inventory.remove(item);
    }
    /**
     * Removes the first inventory item matching a name.
     *
     * @param itemName the item name to remove
     */
    public void removeItemName(String itemName) {
        for (Item item : inventory) {
            if (item.getName().equals(itemName)) {
                removeItem(item);
                return;
            }
        }
    }
    /**
     * Returns the number of items in the inventory.
     *
     * @return the inventory size
     */
    public int inventorySize() {
        return inventory.size();
    }
    /**
     * Reports whether the inventory contains an item.
     *
     * @param item the item to find
     * @return {@code true} if the item is present
     */
    public boolean hasItem(Item item) {
        return inventory.contains(item);
    }
    /**
     * Reports whether an item with the given name is in the inventory.
     *
     * @param itemName the item name to find
     * @return {@code true} if a matching item is present
     */
    public boolean hasItemName(String itemName) {
        for (Item item : inventory) {
            if (item.getName().equals(itemName)) {
                return true;
            }
        }
        return false;

    }
    /**
     * Uses an item if it is in the inventory and usable.
     *
     * @param item the item to use
     */
    public void useItem(Item item) {
        if (inventory.contains(item) && item.isUsable()) {
            modifyHealth(item.getEffectValue());
            inventory.remove(item);
        }
        System.out.println("You used " + item.getName() + "...\n" + "***" + item.getEffectText() + "***");
    }
    /**
     * Reports whether the player has run out of health.
     *
     * @return {@code true} if health is zero or less
     */
    public boolean isDead() {
        if (getHealth() <= 0) {
            return true;
        }
        return false;
    }

}