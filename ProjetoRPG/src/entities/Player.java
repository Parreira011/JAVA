package entities;

public abstract class Player extends Character {
    
    public Player(String name, int health, int attack, int defense) {
        super(name, health, attack, defense);
    }
    
    public void rest() {
        heal(20);
        System.out.println(getName() + " descansou e recuperou energias!");
    }
    
    @Override
    public abstract void specialAbility();
    
    @Override
    public abstract void levelUp();
}