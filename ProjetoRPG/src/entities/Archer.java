package entities;

public class Archer extends Player {
    private int precision;
    
    public Archer(String name) {
        super(name, 100, 12, 8);
        this.precision = 80;
    }
    
    @Override
    public void specialAbility() {
        if (precision >= 60) {
            System.out.println(getName() + " usa DISPARO PRECISO! Ataque certeiro com dano crítico!");
            precision -= 20;
        } else {
            System.out.println("Precisão insuficiente! Necessário 60, possui: " + precision);
        }
    }
    
    @Override
    public void levelUp() {
        setLevel(getLevel() + 1);
        setMaxHealth(getMaxHealth() + 20);
        setAttack(getAttack() + 6);
        setDefense(getDefense() + 2);
        setHealth(getMaxHealth());
        precision += 5;
        
        System.out.println(getName() + " subiu para o nível " + getLevel() + "!");
    }
    
    @Override
    public void showStatus() {
        super.showStatus();
        System.out.println("Precisão: " + precision + "%");
    }
}