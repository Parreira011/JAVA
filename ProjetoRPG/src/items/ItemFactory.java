package items;
import java.util.Random;

public class ItemFactory {
    private static final Random random = new Random();
    
    @SuppressWarnings("unchecked")
    public static <T extends Item> T createItem(Class<T> itemType) {
        if (itemType == Weapon.class) {
            return (T) createRandomWeapon();
        } else if (itemType == Potion.class) {
            return (T) createRandomPotion();
        }
        throw new IllegalArgumentException("Tipo de item não suportado: " + itemType.getSimpleName());
    }
    
    public static Item createRandomItem() {
        int choice = random.nextInt(2);
        switch (choice) {
            case 0: return createRandomWeapon();
            case 1: return createRandomPotion();
            default: return createRandomPotion();
        }
    }
    
    private static Weapon createRandomWeapon() {
        String[] weapons = {
            "Espada de Ferro", "Arco Curvo", "Cajado Mágico", "Machado de Batalha"
        };
        String[] descriptions = {
            "Uma espada resistente forjada em ferro",
            "Arco elegante com boa precisão", 
            "Cajado imbúido com energia arcana",
            "Machado pesado para combate corpo a corpo"
        };
        int[] attacks = {5, 4, 6, 7};
        
        int index = random.nextInt(weapons.length);
        return new Weapon(weapons[index], descriptions[index], attacks[index]);
    }
    
    private static Potion createRandomPotion() {
        String[] potions = {
            "Poção de Cura Pequena", "Poção de Cura Média", "Poção de Cura Grande"
        };
        String[] descriptions = {
            "Restaura uma pequena quantidade de vida",
            "Restaura uma quantidade moderada de vida", 
            "Restaura uma grande quantidade de vida"
        };
        int[] heals = {20, 40, 60};
        
        int index = random.nextInt(potions.length);
        return new Potion(potions[index], descriptions[index], heals[index]);
    }
}