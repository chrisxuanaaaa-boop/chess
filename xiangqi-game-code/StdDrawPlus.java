import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.Ellipse2D;
import java.util.ArrayList;
import java.util.List;
import java.awt.event.MouseListener;

public class StdDrawPlus extends JPanel {
    private static final int ROWS = 10;
    private static final int COLS = 9;
    private static final int CELL_SIZE = 60;
    private int selectedRow = -1;
    private int selectedCol = -1;
    private boolean isRedTurn = true; // 当前是否是红方回合
    private List<Piece> pieces = new ArrayList<>();
    private JLabel turnLabel; // 显示当前轮到谁的标签

    public StdDrawPlus(JLabel turnLabel) {
        this.turnLabel = turnLabel;
        setPreferredSize(new Dimension(COLS * CELL_SIZE, ROWS * CELL_SIZE));
        setBackground(Color.LIGHT_GRAY);

        addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int col = e.getX() / CELL_SIZE;
                int row = e.getY() / CELL_SIZE;

                if (row >= 0 && row < ROWS && col >= 0 && col < COLS) {
                    handleMove(row, col);
                    repaint();
                }
            }
        });

        // 初始化棋盘上的棋子
        initializePieces();
    }

    private void initializePieces() {
        // 红方棋子初始化
        pieces.add(new Piece("将", true, 0, 4)); // 红方将
        pieces.add(new Piece("兵", true, 0, 0)); // 红方车
        pieces.add(new Piece("兵", true, 0, 8)); // 红方车
        pieces.add(new Piece("兵", true, 0, 1)); // 红方马
        pieces.add(new Piece("兵", true, 0, 7)); // 红方马
        pieces.add(new Piece("兵", true, 0, 3)); // 红方士
        pieces.add(new Piece("兵", true, 0, 5)); // 红方士
        pieces.add(new Piece("炮", true, 2, 1)); // 红方炮
        pieces.add(new Piece("炮", true, 2, 7)); // 红方炮
        pieces.add(new Piece("兵", true, 3, 0)); // 红方兵
        pieces.add(new Piece("兵", true, 3, 2)); // 红方兵
        pieces.add(new Piece("兵", true, 3, 4)); // 红方兵
        pieces.add(new Piece("兵", true, 3, 6)); // 红方兵
        pieces.add(new Piece("兵", true, 3, 8)); // 红方兵

        // 黑方棋子初始化
        pieces.add(new Piece("将", false, 9, 4)); // 黑方将
        pieces.add(new Piece("兵", false, 9, 0)); // 黑方车
        pieces.add(new Piece("兵", false, 9, 8)); // 黑方车
        pieces.add(new Piece("兵", false, 9, 1)); // 黑方马
        pieces.add(new Piece("兵", false, 9, 7)); // 黑方马
        pieces.add(new Piece("兵", false, 9, 3)); // 黑方士
        pieces.add(new Piece("兵", false, 9, 5)); // 黑方士
        pieces.add(new Piece("炮", false, 7, 1)); // 黑方炮
        pieces.add(new Piece("炮", false, 7, 7)); // 黑方炮
        pieces.add(new Piece("兵", false, 6, 0)); // 黑方兵
        pieces.add(new Piece("兵", false, 6, 2)); // 黑方兵
        pieces.add(new Piece("兵", false, 6, 4)); // 黑方兵
        pieces.add(new Piece("兵", false, 6, 6)); // 黑方兵
        pieces.add(new Piece("兵", false, 6, 8)); // 黑方兵
    }

private void handleMove(int row, int col) {
    if (selectedRow == -1 && selectedCol == -1) {
        // 选中己方棋子
        for (Piece piece : pieces) {
            if (piece.getRow() == row && piece.getCol() == col && piece.isRed() == isRedTurn) {
                selectedRow = row;
                selectedCol = col;
                return;
            }
        }
    } else {
        Piece selectedPiece = getPieceAt(selectedRow, selectedCol);
        Piece targetPiece = getPieceAt(row, col);

        if (selectedPiece != null && isLegalMove(selectedPiece, row, col)) {
            if (targetPiece != null && targetPiece.isRed() != selectedPiece.isRed()) {
                // 吃“将”直接胜利
                if (targetPiece.getType().equals("将")) {
                    pieces.remove(targetPiece);
                    repaint();
                    JOptionPane.showMessageDialog(this,
                            (targetPiece.isRed() ? "黑方" : "红方") + "胜利！游戏结束。",
                            "游戏结束", JOptionPane.INFORMATION_MESSAGE);
                    disableGame();
                    return;
                }
                pieces.remove(targetPiece);
            }

            selectedPiece.setPosition(row, col);
            selectedRow = -1;
            selectedCol = -1;

            isRedTurn = !isRedTurn;
            updateTurnLabel();
        }
    }
}


    private void disableGame() {
    // 移除鼠标监听器，禁止继续点击
    for (MouseListener ml : getMouseListeners()) {
        removeMouseListener(ml);
    }
    turnLabel.setText("游戏结束");
}

// 按照不同类型的棋子来写规则
 private boolean isLegalMove(Piece piece, int targetRow, int targetCol) {
    int row = piece.getRow();
    int col = piece.getCol();
    String type = piece.getType();
    Piece target = getPieceAt(targetRow, targetCol);

    int dRow = Math.abs(targetRow - row);
    int dCol = Math.abs(targetCol - col);

    switch (type) {
        case "将":
        case "兵":
            return (dRow + dCol == 1); // 任意方向一步

        case "炮":
            if (row != targetRow && col != targetCol) return false; // 只能直线走
            int count = countPiecesBetween(row, col, targetRow, targetCol);

            if (target == null) {
                // 不吃子，必须中间无阻挡
                return count == 0;
            } else {
                // 吃子，必须隔一个棋子
                return count == 1 && target.isRed() != piece.isRed();
            }

        default:
            return false;
    }
}

private int countPiecesBetween(int row1, int col1, int row2, int col2) {
    int count = 0;

    if (row1 == row2) {
        int min = Math.min(col1, col2), max = Math.max(col1, col2);
        for (int c = min + 1; c < max; c++) {
            if (getPieceAt(row1, c) != null) count++;
        }
    } else if (col1 == col2) {
        int min = Math.min(row1, row2), max = Math.max(row1, row2);
        for (int r = min + 1; r < max; r++) {
            if (getPieceAt(r, col1) != null) count++;
        }
    }

    return count;
}


 private Piece getPieceAt(int row, int col) {
    for (Piece piece : pieces) {
        if (piece.getRow() == row && piece.getCol() == col) {
            return piece;
        }
    }
    return null;
}

    private void updateTurnLabel() {
        turnLabel.setText(isRedTurn ? "红方的回合" : "黑方的回合");
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawBoard(g);
        drawPieces(g);
        highlightSelected(g);
    }

    private void drawBoard(Graphics g) {
        g.setColor(Color.BLACK);

        // 绘制水平线
        for (int i = 0; i < ROWS; i++) {
            g.drawLine(30, i * CELL_SIZE+30, (COLS - 1) * CELL_SIZE+30, i * CELL_SIZE+30);
        }

        // 绘制垂直线
        for (int i = 0; i < COLS; i++) {
            if (i == 0 || i == COLS - 1) {
                g.drawLine(i * CELL_SIZE+30, 30, i * CELL_SIZE+30, (ROWS - 1) * CELL_SIZE+30);
            } else {
                g.drawLine(i * CELL_SIZE+30, 30, i * CELL_SIZE+30, 4 * CELL_SIZE+30);
                g.drawLine(i * CELL_SIZE+30, 5 * CELL_SIZE+30, i * CELL_SIZE+30, (ROWS - 1) * CELL_SIZE+30);
            }
        }

        // 绘制九宫格
        g.drawLine(3 * CELL_SIZE+30, 30, 5 * CELL_SIZE+30, 2 * CELL_SIZE+30);
        g.drawLine(5 * CELL_SIZE+30, 30, 3 * CELL_SIZE+30, 2 * CELL_SIZE+30);
        g.drawLine(3 * CELL_SIZE+30, 7 * CELL_SIZE+30, 5 * CELL_SIZE+30, 9 * CELL_SIZE+30);
        g.drawLine(5 * CELL_SIZE+30, 7 * CELL_SIZE+30, 3 * CELL_SIZE+30, 9 * CELL_SIZE+30);
    }

    private void drawPieces(Graphics g) {
        for (Piece piece : pieces) {
            int x = piece.getCol() * CELL_SIZE + CELL_SIZE / 2 - 20;
            int y = piece.getRow() * CELL_SIZE + CELL_SIZE / 2 - 20;

            g.setColor(piece.isRed() ? Color.RED : Color.BLACK);
            g.fillOval(x, y, 40, 40);
            g.setColor(Color.WHITE);
            g.drawString(piece.getType(), x + 10, y + 25);
        }
    }

    private void highlightSelected(Graphics g) {
        if (selectedRow != -1 && selectedCol != -1) {
            Graphics2D g2 = (Graphics2D) g;
            g2.setColor(new Color(255, 0, 0, 128));
            g2.fill(new Ellipse2D.Double(
                    selectedCol * CELL_SIZE + 10,
                    selectedRow * CELL_SIZE + 10,
                    CELL_SIZE - 20,
                    CELL_SIZE - 20
            ));
        }
    }
}
