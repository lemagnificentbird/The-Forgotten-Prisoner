import java.util.ArrayList;
import java.util.Map;
import java.util.HashMap;
import java.util.List;

/**
 * Represents the dungeon's rooms and connections between them.
 */
public class Dungeon {
    // HashMap for Room lookup 
    private Map<Integer, Room> rooms = new HashMap<>();
    // Graph implmentation as Adjacency List of Room ID and neighboring RoomID list
    private Map<Integer, List<Integer>> adj = new HashMap<>();

    /**
     * Adds a room to the dungeon.
     *
     * @param room the room to add
     */
    public void addRoom(Room room) {
        int roomID = room.getRoomID();

        rooms.put(roomID, room);
        adj.put(roomID, new ArrayList<>());
    }
    /**
     * Creates a bidirectional connection between two rooms.
     *
     * @param u the first room identifier
     * @param v the second room identifier
     */
    public void addEdge(int u, int v) {
        if (!rooms.containsKey(u) || !rooms.containsKey(v)) {
            System.out.println("Error: Either room does not exist.");
            return;
        }
        adj.get(u).add(v);
        adj.get(v).add(u);
    }
    /**
     * Removes a connection between two rooms.
     *
     * @param u the first room identifier
     * @param v the second room identifier
     */
    public void removeEdge(int u, int v) {
        if (!rooms.containsKey(u) || !rooms.containsKey(v)) {
            System.out.println("Error: Either room does not exist.");
            return;
        }
        adj.get(u).remove(Integer.valueOf(v));
        adj.get(v).remove(Integer.valueOf(u));
        
    }
    /**
     * Reports whether two rooms are connected.
     *
     * @param u the first room identifier
     * @param v the second room identifier
     * @return {@code true} if a connection exists
     */
    public boolean hasEdge(int u, int v) {
        if (!adj.containsKey(u)) {
            return false;
        }
        return adj.get(u).contains(v);
    }
    /**
     * Adds or removes a dungeon connection.
     *
     * @param v the first room identifier
     * @param u the second room identifier
     * @param flag {@code 0} to remove or {@code 1} to add
     */
    public void modifyDungeon(int v, int u, int flag) {
        if (flag == 0) {
            removeEdge(u, v);
        }
        if (flag == 1) {
            addEdge(u, v);
        }
    }
    /**
     * Returns the rooms adjacent to a room.
     *
     * @param u the room identifier
     * @return a list of adjacent room identifiers
     */
    public List<Integer> neighborsOf(int u) {
        return adj.get(u);
    }
    /**
     * Returns the number of rooms in the dungeon.
     *
     * @return the room count
     */
    public int vertexCount() {
        return rooms.keySet().size();
    }

    /**
     * Returns a room by identifier.
     *
     * @param ID the room identifier
     * @return the matching room, or {@code null} if none exists
     */
    public Room getRoom(int ID) {
        return rooms.get(ID);
    }

    /**
     * Creates the dungeon rooms, items, and initial connections.
     */
    public void createDungeon() {

        // Rooms
    Room foggycell = new Room( 0, 
        "Foggy Cell", 
        "This is the cell your captors are holding you in", "Fog rolls in from an opening" );
    addRoom(foggycell);
    Room hallway = new Room(1, 
        "Collapsing Hallway", 
        "As you enter the ruined hallway you pick your way through fallen rubble and debris. Reaching the end, you are met with three different paths", 
        "You see a rickety hallway");
    addRoom(hallway);
    Room cave = new Room(2, 
        "Cave", 
        "You enter the dark cave, without a light source it's impossible to see", 
        "The paved stones give way to natural rocky formations");
    addRoom(cave);
    Room hole = new Room(3, 
        "Hole", 
        "Moving around the cave, the floor suddenly disappears beneath you as you slide down into a deep hole. Good luck getting out", 
        "There is room to move around");
    addRoom(hole);
    Room barracks = new Room(4, 
        "Barracks Room", 
        "Entering through the wooden doorway you see the flickering light of torches. Looking around you see rows of what appear to be dog beds paired with a strong animal scent ", 
        "A warm glow emits from the wooden doorway");
    addRoom(barracks);
    Room emptyRoom = new Room(5,
        "Empty Room", 
        "Upon entering you are greeted by... nothing. This room is uncomfortably empty", 
        "A wooden door lies ahead");
    addRoom(emptyRoom);
    Room lockedDoor = new Room(6,
        "Metal Doorway", 
        "The metal door is shut and sealed with a rusty lock, you try to break it off but to no avail. Perhaps there is a key somewhere in the dungeon", 
        "You see a large metal door, move closer to inspect");
    addRoom(lockedDoor);
    Room exit = new Room(7,
        "exit", 
        "Following the stairs up you find a trapdoor. Upon opening it you are bathed in sunlight and warmth", 
        "On the other side of the door is a winding stairway leading up");
    addRoom(exit);
    Room ledge = new Room(8,
        "Cave Ledge",
        "You shimmy your way across the ledge being careful not to fall into the deep hole. This looks like the perfect location to hide something important",
        "A soft glint can be seen in the torchlight");
    addRoom(ledge);


        // Items
    Item rock = new Item(
        "Rock",
        "A normal useless rock", 
        0, false, 0, "");
    Item healthPotion = new Item(
        "Health Potion",
        "Restores 30 health",
        30, true, 30, 
        "As the red liquid swirls down your throat you feel your pain numb. Restored 30 health...");
    Item key = new Item("Rusty Key", 
        "A plain metal key covered in rust", 
         0, false, 0, null);
    Item torch = new Item("Torch", 
        "The flickering glow from this torch let's you see better",
        20, false, 0, "");
    Item bagOfHerbs = new Item("Bag of Herbs",
        "A bag of healing herbs. Can be used to restore 10 Health", 
        10, true, 10, 
        "You crush the herbs into a powder and apply to your wounds. Restored 10 health");


    // Place items in rooms
    hallway.addRoomItem(rock);
    barracks.addRoomItem(healthPotion);
    barracks.addRoomItem(torch);
    ledge.addRoomItem(key);
    cave.addRoomItem(bagOfHerbs);
    hole.addRoomItem(torch);

    // Default room connectors
    addEdge(0, 1);
    addEdge(1, 2);
    addEdge(1, 4);
    addEdge(1, 6);

    addEdge(2, 3);

    addEdge(4, 5);



    
    }

}
