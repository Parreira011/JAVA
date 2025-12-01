package utils;

public class GameUtils {
    
    public static <T> String formatGameText(T text, String style) {
        switch (style.toLowerCase()) {
            case "title":
                return "[ " + text + " ]";
            case "important":
                return "*** " + text + " ***";
            case "warning":
                return "!!! " + text + " !!!";
            case "success":
                return ">>> " + text + " <<<";
            default:
                return text.toString();
        }
    }
    
    public static void clearScreen() {
        try {
            if (System.getProperty("os.name").contains("Windows")) {
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else {
                new ProcessBuilder("clear").inheritIO().start().waitFor();
            }
        } catch (Exception e) {
            for (int i = 0; i < 50; i++) {
                System.out.println();
            }
        }
    }
    
    public static void sleep(int milliseconds) {
        try {
            Thread.sleep(milliseconds);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}