package entities;
import java.util.Random;

public class EnemyFactory {
    private static final Random random = new Random();
    
    public static Enemy createRandomEnemy() {
        String[] enemies = {"Goblin", "Orc", "Esqueleto", "Lobo Selvagem", "Aranha Gigante"};
        int index = random.nextInt(enemies.length);
        
        switch (index) {
            case 0: return new Enemy("Goblin", 30, 8, 3, 10);
            case 1: return new Enemy("Orc", 50, 12, 5, 20);
            case 2: return new Enemy("Esqueleto", 25, 10, 2, 15);
            case 3: return new Enemy("Lobo Selvagem", 35, 9, 4, 12);
            case 4: return new Enemy("Aranha Gigante", 40, 11, 3, 18);
            default: return new Enemy("Goblin", 30, 8, 3, 10);
        }
    }
    
    public static Enemy createBoss() {
        return new Enemy("Dragão Negro", 200, 25, 15, 100);
    }
}