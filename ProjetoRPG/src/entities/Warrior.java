package entities;

public class Warrior extends Player {
    private int rage;
    
    public Warrior(String name) {
        super(name, 120, 15, 10);
        this.rage = 0;
    }
    
    @Override
    public void specialAbility() {
        if (rage >= 50) {
            System.out.println(getName() + " usa FÚRIA DO GUERREIRO! Ataque duplicado!");
            rage -= 50;
        } else {
            System.out.println("Fúria insuficiente! Necessário 50, possui: " + rage);
        }
    }
    
    @Override
    public void levelUp() {
        setLevel(getLevel() + 1);
        setMaxHealth(getMaxHealth() + 25);
        setAttack(getAttack() + 5);
        setDefense(getDefense() + 3);
        setHealth(getMaxHealth());
        
        System.out.println(getName() + " subiu para o nível " + getLevel() + "!");
    }
    
    public void increaseRage(int amount) {
        rage = Math.min(100, rage + amount);
    }
    
    @Override
    public void showStatus() {
        super.showStatus();
        System.out.println("Fúria: " + rage + "/100");
    }
}