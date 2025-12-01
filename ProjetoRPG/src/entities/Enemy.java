package entities;

public class Enemy extends Character {
    private int experienceReward;
    
    public Enemy(String name, int health, int attack, int defense, int experienceReward) {
        super(name, health, attack, defense);
        this.experienceReward = experienceReward;
    }
    
    @Override
    public void specialAbility() {
        System.out.println(getName() + " usa um ataque especial!");
    }
    
    @Override
    public void levelUp() {
        // Inimigos não sobem de nível
    }
    
    public int getExperienceReward() {
        return experienceReward;
    }
    
    @Override
    public void showStatus() {
        System.out.println("\n=== INIMIGO: " + getName().toUpperCase() + " ===");
        System.out.println("Vida: " + getHealth() + "/" + getMaxHealth());
        System.out.println("Ataque: " + getAttack());
        System.out.println("Defesa: " + getDefense());
    }
}