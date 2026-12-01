import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Queue;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

/**
 * Runs the dungeon game's state, input, events, and player progression.
 */
public class Game {
    private Player player;
    private Dungeon dungeon;
    private Scanner scanner;
    private List<Integer> nextRooms;
    private Queue<Event> events;
    /**
     * Creates a game using the supplied input scanner.
     *
     * @param scanner the scanner used for player input
     */
    public Game(Scanner scanner) {
        this.scanner = scanner;
        this.player = new Player(40, 0);
        this.dungeon = new Dungeon();
        nextRooms = new ArrayList<>();
        events = new ArrayDeque<>();
    }

    /**
     * Initializes and runs the main game loop.
     */
    public void startGame() {
        dungeon.createDungeon();
        createEvents();
        System.out.println("You awake from unconsciousness in a dark and foggy prison cell. Your head is pounding and you're covered in blood, much of it is your own\nStaggering to your feet you look around you. Above you in the ceiling there is a dark opening too high up to reach. Ah but's what this? The cell door is off it's hinges and you see no guards around.");
        try {
            Thread.sleep(3000);
            } catch (InterruptedException ie) {
            System.out.println(ie);
            }
        System.out.println("If you act now you might be able to gain freedom before your captors return...");
        try {
            Thread.sleep(3000);
            } catch (InterruptedException ie) {
            System.out.println(ie);
            }
        while (true) {
            displayCurrentRoom();
            checkDungeon();
            movePlayer();
            processEvent();

            if (player.isDead()) {
                System.out.println("Try as you might to succeed, you find your strength failing you. As you collapse the darkness swirls over your eyes and a menacing howling echos through the dungeon...");
                System.out.println("You died. Try again another time");
            try {
                Thread.sleep(3000);
            } catch (InterruptedException ie) {
                System.out.println(ie);
            }
                break;
            }

            if (endIsMet()) {
                break;
            }
    
        }
        



    }

    /**
     * Displays the player's current room.
     */
    public void displayCurrentRoom() {
        int currentRoomID = player.getCurrentRoomID();
        Room room = dungeon.getRoom(currentRoomID);
        System.out.println("====================\nYou are currently in " + room.getRoomName() + ".");
        System.out.println(room.getRoomDescription());
    }
    
    /**
     * Displays available neighboring rooms and navigation options.
     */
    public void displayNavigation() {
        nextRooms.clear();
        int currentRoomID = player.getCurrentRoomID();
        List<Integer> neighborList = dungeon.neighborsOf(currentRoomID);
        System.out.println("------------------------");

        for (int roomID : neighborList) {

            if (player.canBacktrack() && (roomID == player.previousRoomID())) {
                continue;
            }

            nextRooms.add(roomID);
            Room room = dungeon.getRoom(roomID);
            System.out.println(nextRooms.size() + ". " + room.getPreview());

        }
        if (player.canBacktrack()) {
            System.out.println("------------------------\n0. Back");
        }
        System.out.println("9. Inventory");
        System.out.println("Enter a number to venture forward... ");
    }
    /**
     * Displays and processes choices from the player's inventory.
     */
    public void displayInventory() {
        List<Item> items = player.getInventory();
        boolean valid = false;

        while (!valid) {
        System.out.println("------Inventory------");
        if (items.isEmpty()) {
            System.out.println("***Your pockets are empty***");
            System.out.println("Current Health: " + player.getHealth());
            return;
        }
        for (int i = 0; i < items.size(); i++) {
            Item item = items.get(i);
            System.out.println("-----------------------");
            System.out.println((i + 1) + ". " + item.getName() + ": ");
            System.out.println(item.getDesc());
        }
        System.out.println("------------------------\n0. Back");
        System.out.println("Current Health: " + player.getHealth());
        System.out.println("------------------------");
        
        //while (!valid) {
            System.out.println("Chose an item to use... ");
            int choice = playerInput();

            if (choice == 0) {
                return;
            }
            if (choice >= 1 && choice <= items.size()) { 
                Item choosenItem = items.get(choice - 1);
                if (!choosenItem.isUsable()) {
                    System.out.println("***You cannot use selected item***\n");
                } else {
                    player.useItem(choosenItem);
                }
            } else {
            System.out.println("You waste time fumbling with your pockets as that is not a valid option...");
            }
        }
       

    }
    /**
     * Reads a navigation choice and moves or opens inventory as requested.
     */
    public void movePlayer() {
        displayNavigation();
        boolean valid = false;
        while (!valid) {
            int choice = playerInput();
            if (choice == 0) {
                player.backtrack();
                return;
            } else if (choice == 9) {
                displayInventory();
                displayNavigation();
            } else if (choice >= 1 && choice <= nextRooms.size()) { 
                int destinationID = nextRooms.get(choice - 1);
                player.moveTo(destinationID);
                System.out.println("...");
                pickupItems();
                return;
            } else {
            System.out.println("You stand there foolishly wasting time as that is not a valid option...");
            }
        }

    }
    /**
     * Reads an integer choice from the player.
     *
     * @return the entered integer
     */
    public int playerInput() {
        while (true) {
            try {    
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("You stand there foolishly wasting time as that is not a valid option...");
            }
        }
    }
    /**
     * Adds items from the current room to the player's inventory.
     */
    public void pickupItems() {
        Room currentRoom = dungeon.getRoom(player.getCurrentRoomID());
        List<Item> roomItems = currentRoom.getRoomItems();

        if (roomItems.isEmpty()) {
            return;
        }
        for (Item item : roomItems) {
            player.addItem(item);
            System.out.println("***You pickup a " + item.getName() + "***");
        }
        roomItems.clear();

    }

    /**
     * Updates dungeon connections and state based on the current room.
     */
    public void checkDungeon(){
        // Final door check
        if ((player.getCurrentRoomID() == 6) && (!dungeon.hasEdge(6, 7)) && (player.hasItemName("Rusty Key"))) {
            dungeon.modifyDungeon(6, 7, 1);
            System.out.println("***You shove the key into the rusty lock and turn. The key snaps off in your hand as the metal door gives way with a screech***");
            player.removeItemName("Key");
        }

        // Cave check, add hole to cell
        if ((player.getCurrentRoomID() == 2) && (!dungeon.hasEdge(3, 0))) {
            dungeon.modifyDungeon(3, 0, 1);
        }
        // in hole check, remove hole to cave
        if ((player.getCurrentRoomID() == 3) && (dungeon.hasEdge(3, 2))) {
            dungeon.modifyDungeon(2, 3, 0);
            player.clearNavigation();
        }
        // went through hole, remove hole to cell
        if ((player.getCurrentRoomID() == 0) && (dungeon.hasEdge(3, 0))) {
            dungeon.modifyDungeon(3, 0, 0);
            player.clearNavigation();
        }
        // add cave to hole back
        if ((player.getCurrentRoomID() == 1) && (!dungeon.hasEdge(2, 3))) {
            dungeon.modifyDungeon(2, 3, 1);
        }
        // Torch check, cave to ledge
        if ((player.getCurrentRoomID() == 2) && (!dungeon.hasEdge(2, 8)) && (player.hasItemName("Torch"))) {
            dungeon.modifyDungeon(2, 8, 1);
            System.out.println("***In the torchlight you see a ledge you can carefully navigate***");
        }


    } // checkDungeon end
    /**
     * Creates and shuffles the dungeon event queue.
     */
    public void createEvents() {
        ArrayList<Event> tempEvents = new ArrayList<>();

        Event rockfall = new Event("rock fall", 
            "A large rock falls from the ceiling and hits you. Lose 10 health...", 
            "hurt", -10, null);
        tempEvents.add(rockfall);
        tempEvents.add(rockfall);
        Event spikes = new Event("Spikes", 
            "You fall on spikes and take 20 damage!", 
            "hurt", -20, null);
        tempEvents.add(spikes);
        Event noise = new Event("noise", 
            "A howl echoes throughout the dungeon...", 
            "benign", 0, null);
        tempEvents.add(noise);
        tempEvents.add(noise);
        tempEvents.add(noise);

        Event noise2 = new Event("noise2", 
            "A low growl echoes throughout the dungeon...", 
            "benign", 0, null);
        tempEvents.add(noise2);
        tempEvents.add(noise2);

        Event torchOut = new Event("TorchOut", 
            "Your torch flickers and goes out. Badluck...", 
            "itemRemove", 0, "Torch");
        tempEvents.add(torchOut);
        Event bleed = new Event("Bleed",
            "Your wounds continue to bleed causing a loss of 5 health...",
            "hurt", -5, null);
        tempEvents.add(bleed);
        tempEvents.add(bleed);
        tempEvents.add(bleed);
        tempEvents.add(bleed);



       

        Collections.shuffle(tempEvents);
        events.addAll(tempEvents);
    }
    /**
     * Processes and applies the next dungeon event.
     */
    public void processEvent() {

        if (events.isEmpty()) {
            Event timeup = new Event("Timeup", 
            "Suddenly you hear a ferocious howling and thundering of dog paws. Whipping around, you see kobolds pouring in from every direction. \nJumping at you with razor sharp claws and teeth you try to defend yourself but to no avail. The dungeon masters returned and your time is up...",
            "hurt", -100, null);
            events.add(timeup);
        }

        Event event = events.poll();

        if (event.getType().equals("benign")) {

        } else if (event.getType().equals("hurt")) {
            player.modifyHealth(event.getHealthEffect());

        } else if (event.getType().equals("heal")) {
            player.modifyHealth(event.getHealthEffect());

        } else if (event.getType().equals("itemRemove")) {
            if (player.hasItemName(event.getItemEffect())) {
                player.removeItemName(event.getItemEffect());
                System.out.println(event.getEventText());
                return;
                
            }
            System.out.println("The silence is deafening...");
            return;
        }
        else {
            System.out.println("No event, you found a BUG");
        }
        System.out.println("The dungeon responds...");
        System.out.println("!!! " + event.getEventText() + " !!!");
        try {
            Thread.sleep(3000);
        } catch (InterruptedException ie) {
            System.out.println(ie);
            }

    }
    /**
     * Reports whether the player has reached the exit.
     *
     * @return {@code true} if the player escaped
     */
    public boolean endIsMet() {
        if (player.getCurrentRoomID() == 7) {
            System.out.println("You escaped...this time.");
            System.out.println("Congratulations! You escaped the dungeon!");
            try {
                Thread.sleep(3000);
            } catch (InterruptedException ie) {
                System.out.println(ie);
            }
            return true;
        }
        return false;
    }









}
