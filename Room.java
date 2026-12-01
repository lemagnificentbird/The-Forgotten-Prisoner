import java.util.ArrayList;
import java.util.List;

/**
 * Represents a room and the items contained within it.
 */
public class Room {

    private int roomID;
    private String roomName;
    private String description;
    private String preview;
    private boolean visted = false;
    private List<Item> roomItems;

    /**
     * Creates a room with identifying information and preview text.
     *
     * @param roomID the room identifier
     * @param roomName the room name
     * @param description a detailed description of the room
     * @param preview text shown as a preview of the room
     */
    public Room(int roomID, String roomName, String description, String preview) {
        this.roomID = roomID;
        this.roomName = roomName;
        this.description = description;
        this.preview = preview;
        roomItems = new ArrayList<>();
    }

    /**
     * Returns the room identifier.
     *
     * @return the room identifier
     */
    public int getRoomID() {
        return roomID;
    }

    /**
     * Returns the room name.
     *
     * @return the room name
     */
    public String getRoomName() {
        return roomName;
    }

    /**
     * Returns the room description.
     *
     * @return the room description
     */
    public String getRoomDescription() {
        return description;
    }

    /**
     * Reports whether the room has been visited.
     *
     * @return {@code true} if the room has been visited
     */
    public boolean isVisted() {
        return visted;
    }

    /**
     * Sets whether the room has been visited.
     *
     * @param visted whether the room has been visited
     */
    public void setVisted(boolean visted) {
        this.visted = visted;
    }

    /**
     * Returns the room preview text.
     *
     * @return the room preview text
     */
    public String getPreview() {
        return preview;
    }

    /**
     * Adds an item to the room.
     *
     * @param item the item to add
     */
    public void addRoomItem(Item item) {
        roomItems.add(item);
    }

    /**
     * Returns the items in the room.
     *
     * @return the room's items
     */
    public List<Item> getRoomItems() {
        return roomItems;
    }

    /**
     * Removes an item from the room.
     *
     * @param item the item to remove
     */
    public void removeRoomItem(Item item) {
        roomItems.remove(item);
    }



}
