import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class TicTacToeFrame extends JFrame {
private static final int ROWS = 3;
private static final int COLS = 3;
private String[][] board = new String[ROWS][COLS];
private TicTacToeButton[][] buttons = new TicTacToeButton[ROWS][COLS];
private String currentPlayer = "X";
private int moveCount = 0;
public TicTacToeFrame() {
setTitle("Tic Tac Toe");
setSize(400, 450);
setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
setLayout(new BorderLayout());
JPanel boardPanel = new JPanel();
boardPanel.setLayout(new GridLayout(3, 3));
clearBoard();
ButtonListener listener = new ButtonListener();
for (int r = 0; r < ROWS; r++) {
for (int c = 0; c < COLS; c++) {
buttons[r][c] = new TicTacToeButton(r, c);
buttons[r][c].addActionListener(listener);
boardPanel.add(buttons[r][c]);
}
}
JButton quitButton = new JButton("Quit");
quitButton.addActionListener(e -> System.exit(0));
add(boardPanel, BorderLayout.CENTER);
add(quitButton, BorderLayout.SOUTH);
}
private class ButtonListener implements ActionListener {
public void actionPerformed(ActionEvent e) {
    TicTacToeButton button = (TicTacToeButton) e.getSource();
    int row = button.getRow();
    int col = button.getCol();
    if (!isValidMove(row, col)) {
    JOptionPane.showMessageDialog(null, "Illegal Move!");
    return;
    }
    board[row][col] = currentPlayer;
    button.setText(currentPlayer);
    moveCount++;
    if (moveCount >= 5 && isWin(currentPlayer)) {
    JOptionPane.showMessageDialog(null, currentPlayer + " Wins!");
    askPlayAgain();
    return;
    }
    if (moveCount >= 7 && isTie()) {
    JOptionPane.showMessageDialog(null, "It's a Tie!");
    askPlayAgain();
    return;
    }
    currentPlayer = currentPlayer.equals("X") ? "O" : "X";
}
}
    private void clearBoard() {
    for (int r = 0; r < ROWS; r++) {
    for (int c = 0; c < COLS; c++) {
    board[r][c] = " ";
    }
    }
    }
    private boolean isValidMove(int row, int col) {
    return board[row][col].equals(" ");
    }
    private boolean isWin(String player) {
    return isRowWin(player) || isColWin(player) || isDiagnalWin(player);
    }
    private boolean isRowWin(String player) {
    for (int r = 0; r < ROWS; r++) {
    if (board[r][0].equals(player) &&
    board[r][1].equals(player) &&
    board[r][2].equals(player))
    return true;
    }
    return false;
    }
    private boolean isColWin(String player) {
    for (int c = 0; c < COLS; c++) {
    if (board[0][c].equals(player) &&
    board[1][c].equals(player) &&
    board[2][c].equals(player))
    return true;
    }
    return false;
    }
    private boolean isDiagnalWin(String player) {
    return (board[0][0].equals(player) &&
    board[1][1].equals(player) &&
    board[2][2].equals(player)) ||
    (board[0][2].equals(player) &&
     board[1][1].equals(player) &&
     board[2][0].equals(player));
    }
    private boolean isTie() {
    for (int r = 0; r < ROWS; r++) {
    for (int c = 0; c < COLS; c++) {
    if (board[r][c].equals(" "))
    return false;
    }
    }
    return true;
    }
    private void askPlayAgain() {
        int response = JOptionPane.showConfirmDialog(
                this,
                "Play Again?",
                "Game Over",
                JOptionPane.YES_NO_OPTION);
        if (response == JOptionPane.YES_OPTION) {
        resetGame();
        } else {
        System.exit(0);
        }
    }
    private void resetGame() {
        currentPlayer = "X";
        moveCount = 0;
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                board[r][c] = " ";
                buttons[r][c].setText("");
            }
        }
    }
}