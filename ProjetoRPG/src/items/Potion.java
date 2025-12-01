package items;

public class Potion implements Item {
    private String name;
    private String description;
    private int healAmount;
    
    public Potion(String name, String description, int healAmount) {
        this.name = name;
        this.description = description;
        this.healAmount = healAmount;
    }
    
    @Override
    public String getName() {
        return name;
    }
    
    @Override
    public String getDescription() {
        return description + " (cura " + healAmount + " HP)";
    }
    
    @Override
    public void use() {
        System.out.println("Você usou " + name + " e recuperou " + healAmount + " de vida!");
    }
    
    @Override
    public String toString() {
        return name + " - " + description;
    }
    
    public int getHealAmount() {
        return healAmount;
    }
}