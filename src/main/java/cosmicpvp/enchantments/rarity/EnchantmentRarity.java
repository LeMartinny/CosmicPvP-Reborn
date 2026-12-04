package cosmicpvp.enchantments.rarity;

public enum EnchantmentRarity {
    SIMPLE("Simple", "White", false),
    UNIQUE("Unique", "Lime",false),
    ULTIMATE("Ultimate", "Yellow",false),
    ELITE("Elite","Light Blue",false),
    LEGENDARY("Legendary", "Orange",false),
    SOUL("Soul", "Red",true);

    private final String displayName;
    private final String color;
    private final boolean isSpecial;

    EnchantmentRarity(String displayName, String color, boolean isSpecial) {
        this.displayName = displayName;
        this.color = color;
        this.isSpecial = isSpecial;
    }

    public String getDisplayName(){
        return displayName;
    }

    public String getColor(){
        return color;
    }

    public boolean IsSpecial(){
        return isSpecial;
    }
}