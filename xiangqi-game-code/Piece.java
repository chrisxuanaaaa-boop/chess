public class Piece {
    private String type;  // 棋子的类型（例如 "将" 或 "车"）
    private boolean isRed; // 判断棋子是红方还是黑方
    private int row, col;  // 棋子的当前位置

    public Piece(String type, boolean isRed, int row, int col) {
        this.type = type;
        this.isRed = isRed;
        this.row = row;
        this.col = col;
    }

    public String getType() {
        return type;
    }

    public boolean isRed() {
        return isRed;
    }

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }

    public void setPosition(int row, int col) {
        this.row = row;
        this.col = col;
    }
}