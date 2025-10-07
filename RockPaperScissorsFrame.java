import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

public class RockPaperScissorsFrame extends JFrame
{
    private JButton rockBtn, paperBtn, scissorsBtn, quitBtn;
    private JTextField playerWinsField, compWinsField, tiesField;
    private JTextArea resultsArea;

    private int playerWins = 0;
    private int compWins = 0;
    private int ties = 0;
    private String lastPlayerMove = "";

    private int playerRockCount = 0;
    private int playerPaperCount = 0;
    private int playerScissorsCount = 0;

    private Random rand = new Random();

    private final Strategy cheat = new Cheat();
    private final Strategy randomStrategy = new RandomStrategy();
    private final Strategy leastUsed = new LeastUsed();
    private final Strategy mostUsed = new MostUsed();
    private final Strategy lastUsed = new LastUsed();

    public RockPaperScissorsFrame()
    {
        super("RPS Martin");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 400);
        setLayout(new BorderLayout(10,10));

        JPanel buttonPanel = new JPanel();
        buttonPanel.setBorder(BorderFactory.createTitledBorder("Choose your move"));
        rockBtn = new JButton("Rock");
        paperBtn = new JButton("Paper");
        scissorsBtn = new JButton("Scissors");
        quitBtn = new JButton("Quit");

        buttonPanel.add(rockBtn);
        buttonPanel.add(paperBtn);
        buttonPanel.add(scissorsBtn);
        buttonPanel.add(quitBtn);

        add(buttonPanel, BorderLayout.NORTH);

        JPanel statsPanel = new JPanel(new GridLayout(3,2,5,5));
        statsPanel.setBorder(BorderFactory.createTitledBorder("Game Stats"));

        statsPanel.add(new JLabel("Player Wins:"));
        playerWinsField = new JTextField("0");
        playerWinsField.setEditable(false);
        statsPanel.add(playerWinsField);

        statsPanel.add(new JLabel("Computer Wins:"));
        compWinsField = new JTextField("0");
        compWinsField.setEditable(false);
        statsPanel.add(compWinsField);

        statsPanel.add(new JLabel("Ties:"));
        tiesField = new JTextField("0");
        tiesField.setEditable(false);
        statsPanel.add(tiesField);

        add(statsPanel, BorderLayout.WEST);

        resultsArea = new JTextArea(10, 30);
        resultsArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(resultsArea);
        add(scrollPane, BorderLayout.CENTER);

        ActionListener moveListener = e -> {
            String playerMove = "";
            if(e.getSource() == rockBtn) playerMove = "R";
            if(e.getSource() == paperBtn) playerMove = "P";
            if(e.getSource() == scissorsBtn) playerMove = "S";
            playRound(playerMove);
        };

        rockBtn.addActionListener(moveListener);
        paperBtn.addActionListener(moveListener);
        scissorsBtn.addActionListener(moveListener);

        quitBtn.addActionListener(e -> {
            Scanner in = new Scanner(System.in);
            boolean done = SafeInput.getYNConfirm(in, "Are you sure you want to quit?");
            if(done) System.exit(0);
        });

        setVisible(true);
    }

    private void playRound(String playerMove)
    {
        switch (playerMove)
        {
            case "R": playerRockCount++; break;
            case "P": playerPaperCount++; break;
            case "S": playerScissorsCount++; break;
        }

        int roll = rand.nextInt(100) + 1;
        Strategy strategy;
        String strategyName;

        if(roll <= 10) { strategy = cheat; strategyName = "Cheat"; }
        else if(roll <= 30) { strategy = leastUsed; strategyName = "Least Used"; }
        else if(roll <= 50) { strategy = mostUsed; strategyName = "Most Used"; }
        else if(roll <= 70) { strategy = lastUsed; strategyName = "Last Used"; }
        else { strategy = randomStrategy; strategyName = "Random"; }

        String computerMove = strategy.getMove(playerMove);
        String result = determineWinner(playerMove, computerMove);

        resultsArea.append(result + " (" + strategyName + ")\n");
        updateStatsDisplay();

        lastPlayerMove = playerMove;
    }

    private String determineWinner(String player, String computer)
    {
        if(player.equals(computer)) {
            ties++;
            return describeMove(player, computer) + " (Tie)";
        }

        switch (player)
        {
            case "R": return (computer.equals("S")) ? playerWin("Rock beats Scissors")
                    : compWin("Paper beats Rock");
            case "P": return (computer.equals("R")) ? playerWin("Paper beats Rock")
                    : compWin("Scissors beats Paper");
            case "S": return (computer.equals("P")) ? playerWin("Scissors beats Paper")
                    : compWin("Rock beats Scissors");
        }
        return "Invalid move";
    }

    private String playerWin(String msg)
    {
        playerWins++;
        return msg + " (Player wins)";
    }

    private String compWin(String msg)
    {
        compWins++;
        return msg + " (Computer wins)";
    }

    private String describeMove(String p, String c)
    {
        return "Both chose " + moveToWord(p);
    }

    private String moveToWord(String move)
    {
        switch (move)
        {
            case "R": return "Rock";
            case "P": return "Paper";
            case "S": return "Scissors";
        }
        return "Unknown";
    }

    private void updateStatsDisplay()
    {
        playerWinsField.setText(String.valueOf(playerWins));
        compWinsField.setText(String.valueOf(compWins));
        tiesField.setText(String.valueOf(ties));
    }

    private class RandomStrategy implements Strategy {
        @Override
        public String getMove(String playerMove) {
            int val = rand.nextInt(3);
            return switch (val) {
                case 0 -> "R";
                case 1 -> "P";
                default -> "S";
            };
        }
    }

    private class LeastUsed implements Strategy {
        @Override
        public String getMove(String playerMove) {
            int min = Math.min(Math.min(playerRockCount, playerPaperCount), playerScissorsCount);
            if (min == playerRockCount) return "P";
            if (min == playerPaperCount) return "S";
            return "R";
        }
    }

    private class MostUsed implements Strategy {
        @Override
        public String getMove(String playerMove) {
            int max = Math.max(Math.max(playerRockCount, playerPaperCount), playerScissorsCount);
            if (max == playerRockCount) return "P";
            if (max == playerPaperCount) return "S";
            return "R";
        }
    }

    private class LastUsed implements Strategy {
        @Override
        public String getMove(String playerMove) {
            if (lastPlayerMove.isEmpty()) return randomStrategy.getMove(playerMove);
            switch (lastPlayerMove) {
                case "R": return "P";
                case "P": return "S";
                case "S": return "R";
            }
            return "R";
        }
    }
}
