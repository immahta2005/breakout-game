
import controller.GameManager;
import javax.swing.JFrame;

public class Main {
    public static void main(String[] args) {

        //create the game controller
        GameManager game = new GameManager();

        //make the main window frame
        JFrame window = new JFrame("Breakout Game - MVC");
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        //set window size
        window.setSize(816, 639);
        window.setResizable(false);
        window.setLocationRelativeTo(null);

        //add the acm program to the window
        window.add(game);


        game.init();

        //show the window
        window.setVisible(true);

        //start the game loop
        game.start();
    }
}
