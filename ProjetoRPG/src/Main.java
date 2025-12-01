public class Main {
    public static void main(String[] args) {
        System.out.println("=== BEM-VINDO AO RPG TEXTUAL ===");
        System.out.println("Iniciando jogo...");
        
        try {
            Game game = new Game();
            game.startGame();
        } catch (Exception e) {
            System.out.println("Erro crítico ao iniciar o jogo: " + e.getMessage());
        }
    }
}