package entities;

public class Mage extends Player {
    private int mana;
    
    public Mage(String name) {
        super(name, 80, 20, 5);
        this.mana = 100;
    }
    
    @Override
    public void specialAbility() {
        if (mana >= 30) {
            System.out.println(getName() + " lança BOLA DE FOGO! Dano mágico triplicado!");
            mana -= 30;
        } else {
            System.out.println("Mana insuficiente! Necessário 30, possui: " + mana);
        }
    }
    
    @Override
    public void levelUp() {
        setLevel(getLevel() + 1);
        setMaxHealth(getMaxHealth() + 15);
        setAttack(getAttack() + 8);
        setDefense(getDefense() + 1);
        setHealth(getMaxHealth());
        mana += 20;
        
        System.out.println(getName() + " subiu para o nível " + getLevel() + "!");
    }
    
    @Override
    public void showStatus() {
        super.showStatus();
        System.out.println("Mana: " + mana + "/100");
    }
    
    public int getMana() { return mana; }
    public void setMana(int mana) { this.mana = mana; }
}