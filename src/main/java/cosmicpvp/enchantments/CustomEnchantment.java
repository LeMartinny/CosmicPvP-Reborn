package cosmicpvp.enchantments;
import cosmicpvp.enchantments.rarity.EnchantmentRarity;
import java.util.Objects;

public class CustomEnchantment{
    
    private final String id;
    private final String baseName;
    private final EnchantmentRarity rarity;
    private final int maxLevel;
    private final int cooldown; // in minecraft ticks
    private final boolean obtainableNormal; // Determina si es posible obtenerlo de forma normal o depende de algun evento o drop.
    private boolean enabled;
    private final AppliesTo[] canBeAppliedTo;
    private final String description;
    
    public CustomEnchantment(String id, String baseName, EnchantmentRarity rarity, int maxLevel, int cooldown, boolean obtainable, AppliesTo[] canBeAppliedTo, String description){

        // Null validations
        this.id = Objects.requireNonNull(id, "ID cannot be null");
        this.baseName = Objects.requireNonNull(baseName, "Base name cannot be null");
        this.rarity = Objects.requireNonNull(rarity, "Rarity cannot be null");
        this.description = Objects.requireNonNull(description, "Description cannot be null");
        this.canBeAppliedTo = Objects.requireNonNull(canBeAppliedTo, "Applicable items cannot be null").clone();

        // String validations
        if (id.isBlank()) {
            throw new IllegalArgumentException("ID cannot be empty");
        }

        if (baseName.isBlank()) {
            throw new IllegalArgumentException("Base name cannot be empty");
        }

        // Numeric validations
        if (maxLevel < 1) {
            throw new IllegalArgumentException("Max level must be at least 1");
        }

        if (cooldown < 0) {
            throw new IllegalArgumentException("Cooldown cannot be negative");
        }

        if (description.isBlank()) {
            throw new IllegalArgumentException("Description cannot be empty");
        }

        this.maxLevel = maxLevel;
        this.cooldown = cooldown;
        this.obtainableNormal = obtainable;
        this.enabled = true;
    }
    
    public String getId(){
        return id;
    }

    public String getBaseName() {
        return baseName;
    }

    public EnchantmentRarity getRarity(){
        return rarity;
    }

    public int getMaxLevel(){
        return maxLevel;
    }

    public int getCooldown(){
        return cooldown;
    }

    public boolean isObtainable(){
        return obtainableNormal;
    }

    public AppliesTo[] getCanBeAppliedTo() {
        return canBeAppliedTo.clone();
    }

    public String getDescription() {
        return description;
    }

    public boolean isEnabled(){
        return enabled;
    }

    public void setEnable(boolean status){
        this.enabled = status;
    }

    public String formatDisplayName(int level) {
        if (level < 1 || level > maxLevel) {
            throw new IllegalArgumentException("Invalid enchantment level: " + level);
        }

        return baseName + " " + toRoman(level);
    }

    private String toRoman(int number) {
        String[] numerals = {
            "I", "II", "III", "IV", "V",
            "VI", "VII", "VIII", "IX", "X"
        };

        if (number > numerals.length) {
            return String.valueOf(number);
        }

        return numerals[number - 1];
    }
}   