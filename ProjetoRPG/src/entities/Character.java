package entities;
import items.Item;
import java.util.ArrayList;
import java.util.List;

public abstract class Character {
    private String name;
    private int level;
    private int health;
    private int maxHealth;
    private int attack;
    private int defense;
    private List<Item> inventory;
    
    public Character(String name, int health, int attack, int defense) {
        this.name = name;
        this.level = 1;
        this.health = health;
        this.maxHealth = health;
        this.attack = attack;
        this.defense = defense;
        this.inventory = new ArrayList<>();
    }
    
    public abstract void specialAbility();
    public abstract void levelUp();
    
    public void takeDamage(int damage) {
        int actualDamage = Math.max(1, damage - defense);
        health -= actualDamage;
        System.out.println(name + " recebeu " + actualDamage + " de dano!");
        
        if (health <= 0) {
            health = 0;
            System.out.println(name + " foi derrotado!");
        }
    }
    
    public void heal(int amount) {
        health = Math.min(maxHealth, health + amount);
        System.out.println(name + " recuperou " + amount + " de vida!");
    }
    
    public boolean isAlive() {
        return health > 0;
    }
    
    public void showStatus() {
        System.out.println("\n=== STATUS DE " + name.toUpperCase() + " ===");
        System.out.println("Nivel: " + level);
        System.out.println("Vida: " + health + "/" + maxHealth);
        System.out.println("Ataque: " + attack);
        System.out.println("Defesa: " + defense);
    }
    
    public void addToInventory(Item item) {
        inventory.add(item);
        System.out.println(item.getName() + " adicionado ao inventario!");
    }
    
    public void showInventory() {
        if (inventory.isEmpty()) {
            System.out.println("Inventario vazio!");
            return;
        }
        
        System.out.println("\n=== INVENTARIO ===");
        for (int i = 0; i < inventory.size(); i++) {
            System.out.println((i + 1) + ". " + inventory.get(i));
        }
    }
    
    public String getName() { return name; }
    public int getLevel() { return level; }
    public int getHealth() { return health; }
    public int getMaxHealth() { return maxHealth; }
    public int getAttack() { return attack; }
    public int getDefense() { return defense; }
    public List<Item> getInventory() { return inventory; }
    
    protected void setLevel(int level) { this.level = level; }
    protected void setHealth(int health) { this.health = health; }
    protected void setMaxHealth(int maxHealth) { this.maxHealth = maxHealth; }
    protected void setAttack(int attack) { this.attack = attack; }
    protected void setDefense(int defense) { this.defense = defense; }
}