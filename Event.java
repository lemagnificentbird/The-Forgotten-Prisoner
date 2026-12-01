
/**
 * Represents a random event and its effect on the player.
 */
public class Event {
    private String name;
    private String text;
    private String type;
    private int healthEffect = 0;
    private String itemEffect = null;
    /**
     * Creates an event with a name, description, type, and effects.
     *
     * @param name the event name
     * @param text text describing the event
     * @param type the event type
     * @param healthEffect the health change applied by the event
     * @param itemEffect the item affected by the event, or {@code null}
     */
    public Event(String name, String text, String type, int healthEffect, String itemEffect) {
        this.name = name;
        this.text = text;
        this.type = type;
        this.healthEffect = healthEffect;
        this.itemEffect = itemEffect;
    }
    /**
     * Returns the event name.
     *
     * @return the event name
     */
    public String getEventName() {
        return name;
    }
    /**
     * Returns the event description.
     *
     * @return the event description
     */
    public String getEventText() {
        return text;
    }
    /**
     * Returns the event type.
     *
     * @return the event type
     */
    public String getType() {
        return type;
    }
    /**
     * Returns the health change applied by the event.
     *
     * @return the health effect
     */
    public int getHealthEffect() {
        return healthEffect;
    }
    /**
     * Returns the item affected by the event.
     *
     * @return the affected item name, or {@code null}
     */
    public String getItemEffect() {
        return itemEffect;
    }
    
}
