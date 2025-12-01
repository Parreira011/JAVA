import java.util.Scanner;
import entities.*;
import items.*;
import world.*;
import combat.*;
import exceptions.*;

public class Game {
    private Player player;
    private Scanner scanner;
    private WorldMap world;
    private boolean gameRunning;
    
    public Game() {
        this.scanner = new Scanner(System.in);
        this.world = new WorldMap();
        this.gameRunning = true;
    }
    
    public void startGame() {
        showIntroduction();
        createPlayer();
        gameLoop();
        endGame();
    }
    
    private void showIntroduction() {
        System.out.println("\n========================================");
        System.out.println("          A MALDIÇÃO DO DRAGÃO          ");
        System.out.println("========================================");
        System.out.println("Ha seculos, o dragao negro aterroriza o reino.");
        System.out.println("Voce e a ultima esperanca para derrota-lo!");
        System.out.println("Encontre a Espada Lendaria e salve nosso povo!\n");
    }
    
    private void createPlayer() {
        System.out.println("Crie seu personagem:");
        System.out.print("Digite o nome do heroi: ");
        String name = scanner.nextLine();
        
        try {
            System.out.println("Escolha uma classe:");
            System.out.println("1 - Guerreiro (Forca +5, Vida +20)");
            System.out.println("2 - Mago (Inteligencia +5, Mana +20)");
            System.out.println("3 - Arqueiro (Agilidade +5, Precisao +20)");
            System.out.print("Opcao: ");
            
            int classChoice = Integer.parseInt(scanner.nextLine());
            
            switch (classChoice) {
                case 1:
                    player = new Warrior(name);
                    break;
                case 2:
                    player = new Mage(name);
                    break;
                case 3:
                    player = new Archer(name);
                    break;
                default:
                    throw new InvalidChoiceException("Classe invalida! Usando Guerreiro como padrao.");
            }
            
            System.out.println("\nPersonagem criado com sucesso!");
            player.showStatus();
            
        } catch (NumberFormatException e) {
            System.out.println("Entrada invalida! Criando Guerreiro como padrao.");
            player = new Warrior(name);
        } catch (InvalidChoiceException e) {
            System.out.println(e.getMessage());
            player = new Warrior(name);
        }
    }
    
    private void gameLoop() {
        while (gameRunning && player.isAlive()) {
            showGameMenu();
            handlePlayerChoice();
            
            if (Math.random() > 0.6) {
                startRandomCombat();
            }
        }
    }
    
    private void showGameMenu() {
        System.out.println("\n=== MENU PRINCIPAL ===");
        System.out.println("1 - Explorar");
        System.out.println("2 - Ver status");
        System.out.println("3 - Ver inventario");
        System.out.println("4 - Descansar (recupera vida)");
        System.out.println("5 - Sair do jogo");
        System.out.print("Escolha uma opcao: ");
    }
    
    private void handlePlayerChoice() {
        try {
            int choice = Integer.parseInt(scanner.nextLine());
            
            switch (choice) {
                case 1:
                    explore();
                    break;
                case 2:
                    player.showStatus();
                    break;
                case 3:
                    player.showInventory();
                    break;
                case 4:
                    player.rest();
                    break;
                case 5:
                    gameRunning = false;
                    System.out.println("Saindo do jogo...");
                    break;
                default:
                    System.out.println("Opcao invalida!");
            }
        } catch (NumberFormatException e) {
            System.out.println("Por favor, digite um numero valido!");
        }
    }
    
    private void explore() {
        Location newLocation = world.explore();
        System.out.println("Voce explorou e chegou em: " + newLocation.getDescription());
        
        if (Math.random() > 0.7) {
            findRandomItem();
        }
    }
    
    private void findRandomItem() {
        Item item = ItemFactory.createRandomItem();
        System.out.println("Voce encontrou: " + item.getName() + "!");
        player.addToInventory(item);
    }
    
    private void startRandomCombat() {
        System.out.println("\n[COMBATE] Um inimigo apareceu!");
        Enemy enemy = EnemyFactory.createRandomEnemy();
        CombatSystem combat = new CombatSystem(player, enemy);
        combat.startCombat();
        
        if (!player.isAlive()) {
            System.out.println("Game Over! Voce foi derrotado...");
        }
    }
    
    private void endGame() {
        System.out.println("\n=== FIM DO JOGO ===");
        if (player.isAlive()) {
            System.out.println("Parabens! Voce sobreviveu a aventura!");
        }
        scanner.close();
    }
}