package ua.goit;

public class App {

    public static void main(String[] args) {
        System.setProperty("java.util.logging.SimpleFormatter.format", "%5$s%n");
        Game game = new Game();
        game.play();
    }
}
