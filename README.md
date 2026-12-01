# The Forgotten Prisoner

**The Forgotten Prisoner** is a text-based dungeon crawler written in Java. You wake in a foggy prison cell with a limited amount of health and must explore a dangerous dungeon, collect useful items, avoid or survive random events, and reach the exit before your strength fails.

## Features

- Console-based dungeon exploration
- Room navigation with a backtracking option
- Inventory management and usable health items
- Random dungeon events that heal or damage the player
- Items that affect exploration, including a torch and rusty key
- Dynamic dungeon connections that open and close as the player progresses
- Multiple item locations and hidden routes

## Requirements

- Java Development Kit (JDK) 8 or newer
- A terminal or command prompt

To check that Java is available, run:

```powershell
java -version
javac -version
```

## How to Run

From the project folder, compile all Java source files:

```powershell
javac *.java
```

Then start the game:

```powershell
java Main
```

At the title screen, press Enter to enter the dungeon. Enter `q` to leave without starting the game.

## How to Play

Your starting health is 40. Health is shown in the inventory menu, and the player dies if it reaches zero.

During movement:

- Enter a numbered room option to move there
- Enter `0` to backtrack, when available
- Enter `9` to open your inventory
- Enter an inventory item's number to use it

Rooms may contain items. Items are collected automatically when the player enters a room.

## Goal

Explore the dungeon and find a path to the exit. Some routes require actions or items:

- The cave may reveal a ledge when a torch is obtained
- Certain passages can collapse or open as the dungeon changes
- A rusty key is needed to unlock the final door
- Random events add urgency and danger while exploring

Reach the exit room to win the game.

## Items

| Item | Effect |
| --- | --- |
| Rock | A non-usable item found in the hallway |
| Health Potion | Restores 30 health |
| Bag of Herbs | Restores 10 health |
| Torch | Reveals a route in the cave |
| Rusty Key | Opens the dungeon's final door |

## Project Structure

| File | Responsibility |
| --- | --- |
| `Main.java` | Displays the title screen and starts the game |
| `Game.java` | Coordinates exploration, events, movement, and inventory actions |
| `Dungeon.java` | Creates rooms, items, and the dungeon's room connections |
| `Player.java` | Tracks health, inventory, position, and backtracking history |
| `Room.java` | Stores room descriptions and room-specific items |
| `Item.java` | Defines item names, descriptions, and effects |
| `Event.java` | Defines random dungeon events and their effects |