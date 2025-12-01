package items;

public class Weapon implements Item {
    private String name;
    private String description;
    private int attackBonus;
    
    public Weapon(String name, String description, int attackBonus) {
        this.name = name;
        this.description = description;
        this.attackBonus = attackBonus;
    }
    
    @Override
    public String getName() {
        return name;
    }
    
    @Override
    public String getDescription() {
        return description + " (+" + attackBonus + " ataque)";
    }
    
    @Override
    public void use() {
        System.out.println("Você equipou " + name + "! Ataque aumentado em " + attackBonus);
    }
    
    @Override
    public String toString() {
        return name + " - " + description;
    }
    
    public int getAttackBonus() {
        return attackBonus;
    }
}