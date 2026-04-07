import javax.swing.*;
import java.awt.*;

public class TicTacToe extends JFrame {

    JButton[] buttons = new JButton[9];
    boolean playerX = true;

    JLabel statusLabel;
    JTextField playerXField, playerOField;

    String playerXName = "Player X";
    String playerOName = "Player O";

    int[][] winCombinations = {
            {0, 1, 2}, {3, 4, 5}, {6, 7, 8},
            {0, 3, 6}, {1, 4, 7}, {2, 5, 8},
            {0, 4, 8}, {2, 4, 6}
    };

    public TicTacToe() {
        setTitle("Tic Tac Toe");
        setSize(400, 520);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // 🔹 Top Panel for Names and Start button
        JPanel topPanel = new JPanel(new GridLayout(3, 2, 5, 5));

        topPanel.add(new JLabel("Player X Name:"));
        playerXField = new JTextField();
        topPanel.add(playerXField);

        topPanel.add(new JLabel("Player O Name:"));
        playerOField = new JTextField();
        topPanel.add(playerOField);

        JButton startButton = new JButton("Start Game");
        startButton.setFont(new Font("Arial", Font.BOLD, 14));
        startButton.addActionListener(e -> startGame());
        topPanel.add(startButton);

        statusLabel = new JLabel("Enter names and click Start", JLabel.CENTER);
        statusLabel.setFont(new Font("Arial", Font.BOLD, 16));
        topPanel.add(statusLabel);

        add(topPanel, BorderLayout.NORTH);

        // 🔹 Game Panel
        JPanel panel = new JPanel(new GridLayout(3, 3));
        for (int i = 0; i < 9; i++) {
            buttons[i] = new JButton("");
            buttons[i].setFont(new Font("Arial", Font.BOLD, 40));
            buttons[i].setEnabled(false);  // Initially disabled
            buttons[i].setFocusPainted(false);

            // Using lambda instead of actionPerformed
            buttons[i].addActionListener(e -> handleClick((JButton) e.getSource()));

            panel.add(buttons[i]);
        }
        add(panel, BorderLayout.CENTER);

        // 🔹 Reset Button
        JButton resetButton = new JButton("Reset Game");
        resetButton.setFont(new Font("Arial", Font.BOLD, 16));
        resetButton.addActionListener(e -> resetGame());
        add(resetButton, BorderLayout.SOUTH);

        setVisible(true);
    }

    // 🔹 Start Game
    private void startGame() {
        playerXName = playerXField.getText().trim();
        playerOName = playerOField.getText().trim();

        if (playerXName.isEmpty()) playerXName = "Player X";
        if (playerOName.isEmpty()) playerOName = "Player O";

        playerX = true;
        statusLabel.setText(playerXName + "'s Turn (X)");

        for (JButton button : buttons) {
            button.setEnabled(true);
            button.setText("");
            button.setBackground(null);
        }
    }

    // 🔹 Handle button click
    private void handleClick(JButton clickedButton) {
        if (!clickedButton.getText().equals("")) return; // Ignore if already clicked

        if (playerX) {
            clickedButton.setText("X");
            clickedButton.setForeground(Color.BLUE);
            statusLabel.setText(playerOName + "'s Turn (O)");
        } else {
            clickedButton.setText("O");
            clickedButton.setForeground(Color.RED);
            statusLabel.setText(playerXName + "'s Turn (X)");
        }

        playerX = !playerX;

        checkWinner();
    }

    // 🔹 Check winner or draw
    private void checkWinner() {
        for (int[] combo : winCombinations) {
            System.out.println(combo[0]+combo[1]+combo[2]);
            String b1 = buttons[combo[0]].getText();
            String b2 = buttons[combo[1]].getText();
            String b3 = buttons[combo[2]].getText();

            if (!b1.equals("") && b1.equals(b2) && b2.equals(b3)) {
                buttons[combo[0]].setBackground(Color.GREEN);
                buttons[combo[1]].setBackground(Color.GREEN);
                buttons[combo[2]].setBackground(Color.GREEN);

                String winner = b1.equals("X") ? playerXName : playerOName;
                JOptionPane.showMessageDialog(this, winner + " Wins!");
                statusLabel.setText(winner + " Wins!");
                disableButtons();
                return;
            }
        }

        boolean draw = true;
        for (JButton button : buttons) {
            if (button.getText().equals("")) {
                draw = false;
                break;
            }
        }

        if (draw) {
            JOptionPane.showMessageDialog(this, "It's a Draw!");
            statusLabel.setText("It's a Draw!");
        }
    }
 // 🔹 Disable all buttons
    private void disableButtons() {
        for (JButton button : buttons) {
            button.setEnabled(false);
        }
    }

   
    // 🔹 Reset the game
    private void resetGame() {
        for (JButton button : buttons) {
            button.setText("");
            button.setEnabled(false);
            button.setBackground(null);
        }
        playerX = true;
        statusLabel.setText("Enter names and click Start");
    }

    public static void main(String[] args) {
        new TicTacToe();
    }
}
