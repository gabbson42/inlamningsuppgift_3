import javax.swing.*;
import java.awt.*;

public class GameBase extends JFrame {

    JPanel base = new JPanel(new BorderLayout());
    JPanel gamePanel = new JPanel(new GridLayout(4,4));
    JPanel sidebar = new JPanel(new GridLayout(3,1));
    JPanel bottomPanel = new JPanel(new FlowLayout());

    JButton newGame = new JButton("New Game");
    JButton autoWin = new JButton("Auto Win");

    JLabel winText = new JLabel("Congratulations, you win!");

    JButton one = new JButton("1"); JButton two = new JButton("2");
    JButton three = new JButton("3"); JButton four = new JButton("4");
    JButton five = new JButton("5"); JButton six = new JButton("6");
    JButton seven = new JButton("7"); JButton eight = new JButton("8");
    JButton nine = new JButton("9"); JButton ten = new JButton("10");
    JButton eleven = new JButton("11"); JButton twelve = new JButton("12");
    JButton thirteen = new JButton("13"); JButton fourteen = new JButton("14");
    JButton fifteen = new JButton("15");

    public GameBase(){

        this.add(base);
        base.add(gamePanel,BorderLayout.CENTER);
        base.add(sidebar, BorderLayout.EAST);
        base.add(bottomPanel, BorderLayout.SOUTH);

        sidebar.add(newGame);
        sidebar.add(autoWin);

        gamePanel.add(one); gamePanel.add(two); gamePanel.add(three);
        gamePanel.add(four); gamePanel.add(five); gamePanel.add(six);
        gamePanel.add(seven); gamePanel.add(eight); gamePanel.add(nine);
        gamePanel.add(ten); gamePanel.add(eleven); gamePanel.add(twelve);
        gamePanel.add(thirteen); gamePanel.add(fourteen); gamePanel.add(fifteen);

        bottomPanel.add(winText);

        pack();
        setVisible(true);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

    }
}
