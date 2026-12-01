/**
 * Represents an inventory item and the effect of using it.
 */
public class Item {
    
    private String name;
    private String desc;
    private int value;
    private boolean usable;
    private int effectValue;
    private String effectText;

    /**
     * Creates an item with descriptive and gameplay properties.
     *
     * @param name the item name
     * @param desc the item description
     * @param value the item value
     * @param usable whether the item can be used
     * @param effectValue the effect applied when used
     * @param effectText text shown after using the item
     */
    public Item(String name, String desc, int value, boolean usable, int effectValue, String effectText) {
        this.name = name;
        this.desc = desc;
        this.value = value;
        this.usable = usable;
        this.effectValue = effectValue;
        this.effectText = effectText;
    }
    /**
     * Returns the item name.
     *
     * @return the item name
     */
    public String getName() {
        return name;
    }
    /**
     * Returns the item description.
     *
     * @return the item description
     */
    public String getDesc() {
        return desc;
    }
    /**
     * Returns the item value.
     *
     * @return the item value
     */
    public int getValue() {
        return value;
    }
    /**
     * Reports whether the item is usable.
     *
     * @return {@code true} if the item can be used
     */
    public boolean isUsable() {
        return usable;
    }
    /**
     * Returns the item's effect value.
     *
     * @return the effect value
     */
    public int getEffectValue() {
        return effectValue;
    }
    /**
     * Returns the text shown after using the item.
     *
     * @return the item effect text
     */
    public String getEffectText() {
        return effectText;
    }
    

}
