package combat;
import entities.Player;
import entities.Enemy;
import java.util.Scanner;

public class CombatSystem {
    private Player player;
    private Enemy enemy;
    private Scanner scanner;
    private boolean combatActive;
    
    public CombatSystem(Player player, Enemy enemy) {
        this.player = player;
        this.enemy = enemy;
        this.scanner = new Scanner(System.in);
        this.combatActive = true;
    }
    
    public void startCombat() {
        System.out.println("\n[COMBATE] COMBATE INICIADO!");
        System.out.println(player.getName() + " vs " + enemy.getName());
        
        while (combatActive && player.isAlive() && enemy.isAlive()) {
            showCombatStatus();
            playerTurn();
            
            if (enemy.isAlive()) {
                enemyTurn();
            }
        }
        
        endCombat();
    }
    
    private void showCombatStatus() {
        System.out.println("\n--- Status do Combate ---");
        System.out.println(player.getName() + ": " + player.getHealth() + "/" + player.getMaxHealth() + " HP");
        System.out.println(enemy.getName() + ": " + enemy.getHealth() + "/" + enemy.getMaxHealth() + " HP");
    }
    
    private void playerTurn() {
        System.out.println("\nSua vez de atacar!");
        System.out.println("1 - Ataque Normal");
        System.out.println("2 - Habilidade Especial");
        System.out.println("3 - Usar Item");
        System.out.println("4 - Tentar Fugir");
        System.out.print("Escolha: ");
        
        try {
            int choice = Integer.parseInt(scanner.nextLine());
            
            switch (choice) {
                case 1:
                    performPlayerAttack();
                    break;
                case 2:
                    player.specialAbility();
                    performPlayerAttack();
                    break;
                case 3:
                    System.out.println("Sistema de itens em desenvolvimento!");
                    break;
                case 4:
                    if (attemptEscape()) {
                        combatActive = false;
                        System.out.println("Voce fugiu do combate!");
                    } else {
                        System.out.println("Falha ao tentar fugir!");
                    }
                    break;
                default:
                    System.out.println("Opcao invalida! Perdeu a vez.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Entrada invalida! Perdeu a vez.");
        }
    }
    
    private void performPlayerAttack() {
        int damage = player.getAttack();
        enemy.takeDamage(damage);
        System.out.println("Voce atacou " + enemy.getName() + " causando " + damage + " de dano!");
        
        if (!enemy.isAlive()) {
            System.out.println("Voce derrotou " + enemy.getName() + "!");
        }
    }
    
    private void enemyTurn() {
        System.out.println("\nVez do " + enemy.getName() + "!");
        
        if (Math.random() > 0.7 && enemy.getHealth() < enemy.getMaxHealth() / 2) {
            enemy.specialAbility();
        }
        
        int damage = enemy.getAttack();
        player.takeDamage(damage);
        System.out.println(enemy.getName() + " atacou voce causando " + damage + " de dano!");
    }
    
    private boolean attemptEscape() {
        return Math.random() > 0.5;
    }
    
    private void endCombat() {
        if (player.isAlive() && !enemy.isAlive()) {
            System.out.println("\n[VITORIA] Voce venceu o combate!");
        } else if (!player.isAlive()) {
            System.out.println("\n[DERROTA] Voce foi derrotado...");
        }
        
        System.out.println("Combate encerrado!");
    }
}